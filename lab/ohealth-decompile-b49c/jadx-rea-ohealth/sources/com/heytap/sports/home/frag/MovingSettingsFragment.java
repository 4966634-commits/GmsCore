package com.heytap.sports.home.frag;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.sports.R$string;
import com.heytap.sports.R$xml;
import com.heytap.sports.home.frag.MovingSettingsFragment;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import com.support.preference.R$id;

/* loaded from: classes7.dex */
public class MovingSettingsFragment extends COUIPreferenceFragment {
    public static /* synthetic */ boolean g0(Preference preference, Object obj) {
        pqc.a().a("moduleid", 3).a("element", Integer.valueOf(((Boolean) obj).booleanValue() ? 3 : 0)).b();
        return true;
    }

    public static /* synthetic */ boolean h0(Preference preference, Object obj) {
        pqc.a().a("moduleid", 2).a("element", Integer.valueOf(((Boolean) obj).booleanValue() ? 2 : 0)).b();
        return true;
    }

    public static /* synthetic */ boolean i0(Preference preference, Object obj) {
        pqc.a().a("moduleid", 1).a("element", Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0)).b();
        return true;
    }

    public static /* synthetic */ boolean j0(Preference preference, Object obj) {
        pqc.a().a("moduleid", 1).a("element", Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0)).b();
        return true;
    }

    public static /* synthetic */ boolean k0(Preference preference, Object obj) {
        pqc.a().a("moduleid", 2).a("element", Integer.valueOf(((Boolean) obj).booleanValue() ? 2 : 0)).b();
        return true;
    }

    public final void l0(int i, int i2) {
        if (!bra.i() && !bra.l()) {
            addPreferencesFromResource(i2);
            Preference preferenceFindPreference = findPreference(getString(R$string.sports_key_switch_auto_pause));
            Preference preferenceFindPreference2 = findPreference(getString(R$string.sports_key_lock_screen_show));
            if (preferenceFindPreference == null || preferenceFindPreference2 == null) {
                return;
            }
            preferenceFindPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.ehc
                @Override // androidx.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return MovingSettingsFragment.k0(preference, obj);
                }
            });
            preferenceFindPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.fhc
                @Override // androidx.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return MovingSettingsFragment.i0(preference, obj);
                }
            });
            return;
        }
        addPreferencesFromResource(i);
        Preference preferenceFindPreference3 = findPreference(getString(R$string.sports_key_switch_auto_pause));
        Preference preferenceFindPreference4 = findPreference(getString(R$string.sports_key_switch_voice));
        Preference preferenceFindPreference5 = findPreference(getString(R$string.sports_key_lock_screen_show));
        if (preferenceFindPreference3 == null || preferenceFindPreference4 == null || preferenceFindPreference5 == null) {
            return;
        }
        preferenceFindPreference4.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.ghc
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference, Object obj) {
                return MovingSettingsFragment.j0(preference, obj);
            }
        });
        preferenceFindPreference3.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.hhc
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference, Object obj) {
                return MovingSettingsFragment.h0(preference, obj);
            }
        });
        preferenceFindPreference5.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.ihc
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference, Object obj) {
                return MovingSettingsFragment.g0(preference, obj);
            }
        });
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle bundle, String str) {
        int intExtra = requireActivity().getIntent().getIntExtra("EXTRA_KEY_MOVEMENT_TYPE", 2);
        if (intExtra == 2 || intExtra == 10) {
            l0(R$xml.sports_running_setting_preferences, R$xml.sports_running_setting_nuvoice_preferences);
        } else {
            l0(R$xml.sports_walk_setting_preferences, R$xml.sports_walk_setting_nuvoice_preferences);
        }
        f2b.c("MovingSettingsFragment", "onCreatePreferences sportMode = " + intExtra);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.toolbar);
        if (cOUIToolbar != null) {
            cOUIToolbar.setVisibility(8);
        }
    }
}
