/*
 * SPDX-FileCopyrightText: 2026, microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.FileProvider
import androidx.core.os.bundleOf
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.preference.Preference
import androidx.preference.PreferenceCategory
import androidx.preference.PreferenceFragmentCompat
import com.google.android.gms.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.microg.gms.wearable.ConfigurationDatabaseHelper
import org.microg.gms.wearable.WearDebugPreferences
import org.microg.gms.wearable.diag.WearDiagnosticsExporter
import androidx.preference.SwitchPreferenceCompat

class WearFragment : PreferenceFragmentCompat() {

    private lateinit var wearConnections: PreferenceCategory
    private lateinit var wearConnectionsAll: Preference
    private lateinit var wearConnectionsNone: Preference
    private lateinit var database: ConfigurationDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        database = ConfigurationDatabaseHelper(context)
    }

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        addPreferencesFromResource(R.xml.preferences_wear)
    }

    @SuppressLint("RestrictedApi")
    override fun onBindPreferences() {
        wearConnections =
            preferenceScreen.findPreference("prefcat_wear_connections") ?: wearConnections
        wearConnectionsAll =
            preferenceScreen.findPreference("pref_wear_connections_all") ?: wearConnectionsAll
        wearConnectionsNone =
            preferenceScreen.findPreference("pref_wear_connections_none") ?: wearConnectionsNone

        val recreateBtn =
            preferenceScreen.findPreference<Preference>("pref_recreate_connection_table")

        val exportDiag =
            preferenceScreen.findPreference<Preference>("pref_wear_export_diagnostics")
        val debuggable =
            (requireContext().applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        exportDiag?.isVisible = debuggable

        fun bindDebugSwitch(key: String, getter: (android.content.Context) -> Boolean, setter: (android.content.Context, Boolean) -> Unit) {
            val sw = preferenceScreen.findPreference<SwitchPreferenceCompat>(key)
            sw?.isVisible = debuggable
            sw?.isChecked = getter(requireContext())
            sw?.setOnPreferenceChangeListener { _, newValue ->
                setter(requireContext(), newValue as Boolean)
                true
            }
        }
        bindDebugSwitch("pref_wear_skip_handshake_peek", WearDebugPreferences::isSkipHandshakePeek, WearDebugPreferences::setSkipHandshakePeek)
        bindDebugSwitch("pref_wear_inbound_listen_mode", WearDebugPreferences::isInboundListenMode, WearDebugPreferences::setInboundListenMode)

        val ukey2Switch =
            preferenceScreen.findPreference<SwitchPreferenceCompat>("pref_wear_ukey2_before_connect")
        ukey2Switch?.isVisible = debuggable
        ukey2Switch?.isChecked = WearDebugPreferences.isUkey2BeforeConnect(requireContext())
        ukey2Switch?.setOnPreferenceChangeListener { _, newValue ->
            WearDebugPreferences.setUkey2BeforeConnect(
                requireContext(),
                newValue as Boolean
            )
            true
        }

        val retryBonded =
            preferenceScreen.findPreference<Preference>("pref_wear_retry_bonded_watch")
        retryBonded?.isVisible = debuggable
        retryBonded?.setOnPreferenceClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                WearDiagnosticsExporter.retryBondedWatchConnect(requireContext())
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.pref_wear_retry_bonded_watch_toast),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            true
        }

        exportDiag?.setOnPreferenceClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    val file = WearDiagnosticsExporter.export(requireContext())
                    val uri = FileProvider.getUriForFile(
                        requireContext(),
                        "${requireContext().packageName}.fileprovider",
                        file
                    )
                    val share = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_STREAM, uri)
                        putExtra(Intent.EXTRA_SUBJECT, file.name)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    withContext(Dispatchers.Main) {
                        startActivity(
                            Intent.createChooser(
                                share,
                                getString(R.string.pref_wear_export_diagnostics_chooser)
                            )
                        )
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            requireContext(),
                            getString(R.string.pref_wear_export_diagnostics_failed, e.message),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
            true
        }

        recreateBtn?.setOnPreferenceClickListener {

            AlertDialog.Builder(requireContext())
                .setTitle(getString(R.string.pref_wear_config_delete_db))
                .setMessage(getString(R.string.pref_wear_recreate_warning_message))
                .setNegativeButton(getString(R.string.pref_wear_recreate_warning_negative), null)
                .setPositiveButton(getString(R.string.pref_wear_recreate_warning_positive)) { _, _ ->
                    lifecycleScope.launch(Dispatchers.IO) {
                        database.resetConnectionConfigurations(database.writableDatabase)

                        withContext(Dispatchers.Main) {
                            updateContent()
                        }
                    }
                }
                .show()

            true
        }
    }

    override fun onResume() {
        super.onResume()
        updateContent()
    }

    override fun onPause() {
        super.onPause()
        database.close()
    }

    private fun updateContent() {
        lifecycleScope.launchWhenResumed {
            val context = requireContext()

            val (configs, showAll) = withContext(Dispatchers.IO) {
                val configs = database.allConfigurations
                val res = configs.take(3).mapIndexed { idx, config ->
                    val pref = WearConfigPreference(context)
                    pref.order = idx
                    pref.connectionConfig = config
                    pref.onPreferenceClickListener = Preference.OnPreferenceClickListener {
                        findNavController().navigate(requireContext(), R.id.openWearConfigDetails, bundleOf(
                            "name" to config.name
                        ))
                        true
                    }
                    pref.key = "pref_wear_conection_" + config.packageName
                    pref
                }.let { it to (it.size < configs.size) }
                database.close()
                res
            }

            wearConnectionsAll.isVisible = showAll
            wearConnections.removeAll()
            for (config in configs) {
                wearConnections.addPreference(config)
            }
            if (showAll) {
                wearConnections.addPreference(wearConnectionsAll)
            } else if (configs.isEmpty()) {
                wearConnections.addPreference(wearConnectionsNone)
            }
        }
    }
}
