/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.utils

import android.content.pm.PackageManager
import android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES
import android.content.pm.PackageManager.GET_SIGNATURES
import android.content.pm.Signature
import android.os.Build
import com.google.android.gms.common.internal.CertData

/** Collects current and rotated signing certificates (APK Signature Scheme v3 history). */
object PackageSigningCertificates {

    @JvmStatic
    fun getSigningCertificates(packageManager: PackageManager, packageName: String): List<CertData> {
        return try {
            if (Build.VERSION.SDK_INT >= 28) {
                val info = packageManager.getPackageInfo(packageName, GET_SIGNING_CERTIFICATES)
                val signingInfo = info.signingInfo ?: return legacySignatures(info.signatures)
                val out = linkedSetOf<CertData>()
                if (signingInfo.hasMultipleSigners()) {
                    signingInfo.apkContentsSigners?.forEach { out.add(CertData(it.toByteArray())) }
                } else {
                    signingInfo.signingCertificateHistory?.forEach { out.add(CertData(it.toByteArray())) }
                    signingInfo.apkContentsSigners?.forEach { out.add(CertData(it.toByteArray())) }
                }
                out.toList()
            } else {
                legacySignatures(
                    packageManager.getPackageInfo(packageName, GET_SIGNATURES).signatures
                )
            }
        } catch (_: PackageManager.NameNotFoundException) {
            emptyList()
        }
    }

    @JvmStatic
    fun getSha1HexDigests(packageManager: PackageManager, packageName: String): List<String> =
        getSigningCertificates(packageManager, packageName).map { it.digest("SHA1").toHexString() }

    @JvmStatic
    fun matchesAnySha1Digest(
        packageManager: PackageManager,
        packageName: String,
        sha1Hex: String?
    ): Boolean {
        if (sha1Hex.isNullOrEmpty()) return false
        val want = sha1Hex.lowercase()
        return getSha1HexDigests(packageManager, packageName).any { it.equals(want, ignoreCase = true) }
    }

    @JvmStatic
    fun hasSha256SigningCertificate(
        packageManager: PackageManager,
        packageName: String,
        sha256Hex: String
    ): Boolean {
        if (sha256Hex.isEmpty()) return false
        val bytes = sha256Hex.hexToByteArray() ?: return false
        return if (Build.VERSION.SDK_INT >= 28) {
            @Suppress("WrongConstant")
            packageManager.hasSigningCertificate(packageName, bytes, 1 /* CERTIFICATE_SHA256 */)
        } else {
            getSigningCertificates(packageManager, packageName).any {
                it.digest("SHA-256").toHexString().equals(sha256Hex, ignoreCase = true)
            }
        }
    }

    private fun legacySignatures(signatures: Array<Signature>?): List<CertData> =
        signatures?.map { CertData(it.toByteArray()) } ?: emptyList()

    private fun String.hexToByteArray(): ByteArray? {
        if (length % 2 != 0) return null
        return try {
            ByteArray(length / 2) { i ->
                substring(i * 2, i * 2 + 2).toInt(16).toByte()
            }
        } catch (_: NumberFormatException) {
            null
        }
    }
}