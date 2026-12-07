package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.util.CursorUtil;
import com.google.android.gms.internal.measurement.c1;
import com.google.android.gms.internal.measurement.d0;
import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.e0;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.y0;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzin;
import com.google.android.gms.measurement.internal.zzmu;
import com.google.android.gms.measurement.internal.zzno;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class rnq extends mls {
    public static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] g = {TtmlNode.ATTR_TTS_ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] h = {DBTableConstants.ECGRecordTable.APPVERSION, "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;"};
    public static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] n = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] o = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public final ipq d;
    public final cks e;

    public rnq(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
        this.e = new cks(zzb());
        this.d = new ipq(this, zza(), "google_app_measurement.db");
    }

    @WorkerThread
    public static void O(ContentValues contentValues, String str, Object obj) {
        ise.f(str);
        ise.l(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    @VisibleForTesting
    private final boolean q0() {
        return zza().getDatabasePath("google_app_measurement.db").exists();
    }

    public final long A(String str) {
        ise.f(str);
        i();
        p();
        try {
            return w().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, b().q(str, cuq.q))))});
        } catch (SQLiteException e) {
            this.zzj().B().c("Error deleting over the limit events. appId", nkr.q(str), e);
            return 0L;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x002d: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x002d */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle A0(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        i();
        p();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = w().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        zzj().F().a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.y0 y0Var = (com.google.android.gms.internal.measurement.y0) ((com.google.android.gms.internal.measurement.u1) ((y0.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.y0.X(), cursorRawQuery.getBlob(0))).zzag());
                        j();
                        Bundle bundleW = com.google.android.gms.measurement.internal.o.w(y0Var.b0());
                        cursorRawQuery.close();
                        return bundleW;
                    } catch (IOException e) {
                        zzj().B().c("Failed to retrieve default event parameters. appId", nkr.q(str), e);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzj().B().b("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    @WorkerThread
    public final long B(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = w().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                this.zzj().B().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final vsq B0(String str, String str2) {
        return z0("events", str, str2);
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0031: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x0031 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<com.google.android.gms.internal.measurement.y0, Long> C(String str, Long l2) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        i();
        p();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = w().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l2)});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        zzj().F().a("Main event not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        Pair<com.google.android.gms.internal.measurement.y0, Long> pairCreate = Pair.create((com.google.android.gms.internal.measurement.y0) ((com.google.android.gms.internal.measurement.u1) ((y0.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.y0.X(), cursorRawQuery.getBlob(0))).zzag()), Long.valueOf(cursorRawQuery.getLong(1)));
                        cursorRawQuery.close();
                        return pairCreate;
                    } catch (IOException e) {
                        zzj().B().d("Failed to merge main event. appId, eventId", nkr.q(str), l2, e);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzj().B().b("Error selecting main event", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00b3: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:16:0x00b3 */
    /* JADX WARN: Removed duplicated region for block: B:133:0x039d  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bgr C0(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        ise.f(str);
        i();
        p();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = w().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", DBTableConstants.ECGRecordTable.APPVERSION, "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    bgr bgrVar = new bgr(this.b.j0(), str);
                    if (!ems.a() || !b().o(cuq.d1) || this.b.O(str).m(zzin.zza.ANALYTICS_STORAGE)) {
                        bgrVar.H(cursorQuery.getString(0));
                    }
                    bgrVar.X(cursorQuery.getString(1));
                    if (!ems.a() || !b().o(cuq.d1) || this.b.O(str).m(zzin.zza.AD_STORAGE)) {
                        bgrVar.d0(cursorQuery.getString(2));
                    }
                    bgrVar.y0(cursorQuery.getLong(3));
                    bgrVar.A0(cursorQuery.getLong(4));
                    bgrVar.w0(cursorQuery.getLong(5));
                    bgrVar.Q(cursorQuery.getString(6));
                    bgrVar.M(cursorQuery.getString(7));
                    bgrVar.s0(cursorQuery.getLong(8));
                    bgrVar.l0(cursorQuery.getLong(9));
                    bgrVar.I(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    bgrVar.i0(cursorQuery.getLong(11));
                    bgrVar.c0(cursorQuery.getLong(12));
                    bgrVar.Z(cursorQuery.getLong(13));
                    bgrVar.T(cursorQuery.getLong(14));
                    bgrVar.P(cursorQuery.getLong(15));
                    bgrVar.q0(cursorQuery.getLong(16));
                    bgrVar.F(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    bgrVar.U(cursorQuery.getString(18));
                    bgrVar.W(cursorQuery.getLong(19));
                    bgrVar.f0(cursorQuery.getLong(20));
                    bgrVar.a0(cursorQuery.getString(21));
                    bgrVar.h(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                    bgrVar.f(cursorQuery.getString(24));
                    bgrVar.o0(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        bgrVar.g(Arrays.asList(cursorQuery.getString(26).split(Consistents.CONTACT_DOS, -1)));
                    }
                    if (css.a() && ((b().y(str, cuq.u0) || b().o(cuq.t0)) && (!ems.a() || !b().o(cuq.d1) || this.b.O(str).m(zzin.zza.ANALYTICS_STORAGE)))) {
                        bgrVar.j0(cursorQuery.getString(28));
                    }
                    if (oss.a() && b().o(cuq.v0)) {
                        f();
                        if (lns.C0(str)) {
                            bgrVar.N((cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true);
                            bgrVar.u0(cursorQuery.getLong(39));
                            if (b().o(cuq.w0)) {
                                bgrVar.m0(cursorQuery.getString(36));
                            }
                        }
                    }
                    bgrVar.E0(cursorQuery.getLong(30));
                    bgrVar.C0(cursorQuery.getLong(31));
                    if (srs.a() && b().y(str, cuq.C0)) {
                        bgrVar.b(cursorQuery.getInt(32));
                        bgrVar.L(cursorQuery.getLong(35));
                    }
                    if (tms.a() && b().y(str, cuq.O0)) {
                        bgrVar.R((cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true);
                    }
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    bgrVar.d(boolValueOf);
                    bgrVar.K(cursorQuery.getInt(37));
                    bgrVar.E(cursorQuery.getInt(38));
                    if (nls.a() && b().y(str, cuq.X0)) {
                        String string = cursorQuery.getString(40);
                        if (string == null) {
                            string = "";
                        }
                        bgrVar.g0(string);
                    }
                    if (b().o(cuq.a1)) {
                        if (!cursorQuery.isNull(41)) {
                            bgrVar.e(Long.valueOf(cursorQuery.getLong(41)));
                        }
                        if (!cursorQuery.isNull(42)) {
                            bgrVar.G(Long.valueOf(cursorQuery.getLong(42)));
                        }
                    }
                    bgrVar.w();
                    if (cursorQuery.moveToNext()) {
                        zzj().B().b("Got multiple records for app, expected one. appId", nkr.q(str));
                    }
                    cursorQuery.close();
                    return bgrVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().B().c("Error querying app. appId", nkr.q(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    @WorkerThread
    public final cns D0(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        ise.f(str);
        ise.f(str2);
        i();
        p();
        Cursor cursor = null;
        try {
            cursorQuery = w().query("user_attributes", new String[]{"set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objH = H(cursorQuery, 1);
                    if (objH == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        cns cnsVar = new cns(str3, cursorQuery.getString(2), str4, j2, objH);
                        if (cursorQuery.moveToNext()) {
                            zzj().B().b("Got multiple records for user property, expected one. appId", nkr.q(str3));
                        }
                        cursorQuery.close();
                        return cnsVar;
                    } catch (SQLiteException e) {
                        e = e;
                        sQLiteException = e;
                        zzj().B().d("Error querying user property. appId", nkr.q(str3), d().g(str4), sQLiteException);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @WorkerThread
    public final ynq E(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        ise.f(str);
        i();
        p();
        String[] strArr = {str};
        ynq ynqVar = new ynq();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseW = w();
                Cursor cursorQuery = sQLiteDatabaseW.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    zzj().G().b("Not updating daily counts, app is not known. appId", nkr.q(str));
                    cursorQuery.close();
                    return ynqVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    ynqVar.b = cursorQuery.getLong(1);
                    ynqVar.a = cursorQuery.getLong(2);
                    ynqVar.c = cursorQuery.getLong(3);
                    ynqVar.d = cursorQuery.getLong(4);
                    ynqVar.e = cursorQuery.getLong(5);
                    ynqVar.f = cursorQuery.getLong(6);
                }
                if (z) {
                    ynqVar.b += j3;
                }
                if (z2) {
                    ynqVar.a += j3;
                }
                if (z3) {
                    ynqVar.c += j3;
                }
                if (z4) {
                    ynqVar.d += j3;
                }
                if (z5) {
                    ynqVar.e += j3;
                }
                if (z6) {
                    ynqVar.f += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(ynqVar.a));
                contentValues.put("daily_events_count", Long.valueOf(ynqVar.b));
                contentValues.put("daily_conversions_count", Long.valueOf(ynqVar.c));
                contentValues.put("daily_error_events_count", Long.valueOf(ynqVar.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(ynqVar.e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(ynqVar.f));
                sQLiteDatabaseW.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return ynqVar;
            } catch (SQLiteException e) {
                zzj().B().c("Error updating daily counts. appId", nkr.q(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return ynqVar;
            }
        } finally {
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:14:0x0059 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[SYNTHETIC] */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final foq E0(String str) {
        Throwable th;
        Cursor cursorQuery;
        Cursor cursor;
        ise.f(str);
        i();
        p();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = w().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    byte[] blob = cursorQuery.getBlob(0);
                    String string = cursorQuery.getString(1);
                    String string2 = cursorQuery.getString(2);
                    if (cursorQuery.moveToNext()) {
                        zzj().B().b("Got multiple records for app config, expected one. appId", nkr.q(str));
                    }
                    if (blob == null) {
                        cursorQuery.close();
                        return null;
                    }
                    foq foqVar = new foq(blob, string, string2);
                    cursorQuery.close();
                    return foqVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().B().c("Error querying remote config. appId", nkr.q(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
            }
        }
    }

    @WorkerThread
    public final ynq F(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return E(j2, str, 1L, false, false, z3, false, z5, z6);
    }

    public final Map<Integer, List<com.google.android.gms.internal.measurement.e0>> F0(String str, String str2) {
        p();
        i();
        ise.f(str);
        ise.f(str2);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = w().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.e0>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.e0 e0Var = (com.google.android.gms.internal.measurement.e0) ((com.google.android.gms.internal.measurement.u1) ((e0.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.e0.K(), cursorQuery.getBlob(1))).zzag());
                        int i2 = cursorQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i2));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i2), arrayList);
                        }
                        arrayList.add(e0Var);
                    } catch (IOException e) {
                        zzj().B().c("Failed to merge filter. appId", nkr.q(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().B().c("Database error querying filters. appId", nkr.q(str), e2);
                Map<Integer, List<com.google.android.gms.internal.measurement.e0>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    public final com.google.android.gms.measurement.internal.b G0(String str) {
        ise.l(str);
        i();
        p();
        return com.google.android.gms.measurement.internal.b.d(K("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    @VisibleForTesting
    @WorkerThread
    public final Object H(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            zzj().B().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            zzj().B().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        zzj().B().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final Map<Integer, List<com.google.android.gms.internal.measurement.g0>> H0(String str, String str2) {
        p();
        i();
        ise.f(str);
        ise.f(str2);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = w().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.g0>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.g0 g0Var = (com.google.android.gms.internal.measurement.g0) ((com.google.android.gms.internal.measurement.u1) ((g0.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.g0.H(), cursorQuery.getBlob(1))).zzag());
                        int i2 = cursorQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i2));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i2), arrayList);
                        }
                        arrayList.add(g0Var);
                    } catch (IOException e) {
                        zzj().B().c("Failed to merge filter", nkr.q(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().B().c("Database error querying filters. appId", nkr.q(str), e2);
                Map<Integer, List<com.google.android.gms.internal.measurement.g0>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> T I(String str, String[] strArr, loq<T> loqVar) throws Throwable {
        Cursor cursorRawQuery;
        ?? r02 = 0;
        try {
            try {
                cursorRawQuery = w().rawQuery(str, strArr);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        T tA = loqVar.a(cursorRawQuery);
                        cursorRawQuery.close();
                        return tA;
                    }
                    zzj().F().a("No data found");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().B().b("Error querying database.", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r02 = str;
                if (r02 != 0) {
                    r02.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r02 != 0) {
            }
            throw th;
        }
    }

    public final zzin I0(String str) {
        ise.l(str);
        i();
        p();
        return zzin.q(K("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String J(long j2) throws Throwable {
        Cursor cursorRawQuery;
        i();
        p();
        Cursor cursor = null;
        try {
            try {
                cursorRawQuery = w().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(j2)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    zzj().F().a("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().B().b("Error selecting expired configs", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = j2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
            }
            throw th;
        }
    }

    @WorkerThread
    public final void J0(String str, String str2) {
        ise.f(str);
        ise.f(str2);
        i();
        p();
        try {
            w().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().B().d("Error deleting user property. appId", nkr.q(str), d().g(str2), e);
        }
    }

    @WorkerThread
    public final String K(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = w().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return str2;
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                this.zzj().B().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final zzin K0(String str) {
        ise.l(str);
        i();
        p();
        zzin zzinVar = (zzin) I("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str}, new loq() { // from class: com.oplus.aiunit.vision.mnq
            @Override // com.oplus.aiunit.vision.loq
            public final Object a(Cursor cursor) {
                return zzin.f(cursor.getString(0), cursor.getInt(1));
            }
        });
        return zzinVar == null ? zzin.c : zzinVar;
    }

    @WorkerThread
    public final List<Pair<com.google.android.gms.internal.measurement.c1, Long>> L(String str, int i2, int i3) {
        byte[] bArrE0;
        long jS;
        long jS2;
        i();
        p();
        int i4 = 1;
        ise.a(i2 > 0);
        ise.a(i3 > 0);
        ise.f(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = w().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i2));
                if (!cursorQuery.moveToFirst()) {
                    List<Pair<com.google.android.gms.internal.measurement.c1, Long>> list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                while (true) {
                    long j2 = cursorQuery.getLong(0);
                    try {
                        bArrE0 = j().e0(cursorQuery.getBlob(i4));
                    } catch (IOException e) {
                        zzj().B().c("Failed to unzip queued bundle. appId", nkr.q(str), e);
                    }
                    if (!arrayList.isEmpty() && bArrE0.length + length > i3) {
                        break;
                    }
                    try {
                        c1.a aVar = (c1.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.c1.C3(), bArrE0);
                        if (!arrayList.isEmpty()) {
                            com.google.android.gms.internal.measurement.c1 c1Var = (com.google.android.gms.internal.measurement.c1) ((Pair) arrayList.get(0)).first;
                            com.google.android.gms.internal.measurement.c1 c1Var2 = (com.google.android.gms.internal.measurement.c1) ((com.google.android.gms.internal.measurement.u1) aVar.zzag());
                            if (!c1Var.g0().equals(c1Var2.g0()) || !c1Var.f0().equals(c1Var2.f0()) || c1Var.v0() != c1Var2.v0() || !c1Var.h0().equals(c1Var2.h0())) {
                                break;
                            }
                            Iterator<com.google.android.gms.internal.measurement.f1> it = c1Var.t0().iterator();
                            while (true) {
                                jS = -1;
                                if (!it.hasNext()) {
                                    jS2 = -1;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.f1 next = it.next();
                                if ("_npa".equals(next.X())) {
                                    jS2 = next.S();
                                    break;
                                }
                            }
                            Iterator<com.google.android.gms.internal.measurement.f1> it2 = c1Var2.t0().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                com.google.android.gms.internal.measurement.f1 next2 = it2.next();
                                if ("_npa".equals(next2.X())) {
                                    jS = next2.S();
                                    break;
                                }
                            }
                            if (jS2 != jS) {
                                break;
                            }
                        }
                        if (!cursorQuery.isNull(2)) {
                            aVar.w0(cursorQuery.getInt(2));
                        }
                        length += bArrE0.length;
                        arrayList.add(Pair.create((com.google.android.gms.internal.measurement.c1) ((com.google.android.gms.internal.measurement.u1) aVar.zzag()), Long.valueOf(j2)));
                    } catch (IOException e2) {
                        zzj().B().c("Failed to merge queued bundle. appId", nkr.q(str), e2);
                    }
                    if (!cursorQuery.moveToNext() || length > i3) {
                        break;
                    }
                    i4 = 1;
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                zzj().B().c("Error querying bundles. appId", nkr.q(str), e3);
                List<Pair<com.google.android.gms.internal.measurement.c1, Long>> list2 = Collections.EMPTY_LIST;
                if (0 != 0) {
                    cursor.close();
                }
                return list2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void L0(String str, String str2) {
        ise.f(str2);
        i();
        p();
        try {
            w().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            zzj().B().c("Error deleting snapshot. appId", nkr.q(str2), e);
        }
    }

    @WorkerThread
    public final List<zzac> M(String str, String str2, String str3) {
        ise.f(str);
        i();
        p();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb.append(" and name glob ?");
        }
        return N(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List<zzmu> M0(String str) {
        ise.f(str);
        i();
        p();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = w().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arrayList.add(new zzmu(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzj().B().c("Error querying trigger uris. appId", nkr.q(str), e);
                List<zzmu> list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
    
        zzj().B().b("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<zzac> N(String str, String[] strArr) {
        i();
        p();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = w().query("conditional_properties", new String[]{"app_id", TtmlNode.ATTR_TTS_ORIGIN, "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    if (arrayList.size() >= 1000) {
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objH = H(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    com.google.android.gms.measurement.internal.o oVarJ = j();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzbf> creator = zzbf.CREATOR;
                    zzbf zzbfVar = (zzbf) oVarJ.y(blob, creator);
                    arrayList.add(new zzac(string, string2, new zzno(string3, cursorQuery.getLong(10), objH, string2), cursorQuery.getLong(8), z, string4, zzbfVar, j2, (zzbf) j().y(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzbf) j().y(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzj().B().b("Error querying conditional user property value", e);
                List<zzac> list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final List<cns> N0(String str) {
        String str2;
        ise.f(str);
        i();
        p();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = w().query("user_attributes", new String[]{"name", TtmlNode.ATTR_TTS_ORIGIN, "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objH = H(cursorQuery, 3);
                    if (objH == null) {
                        zzj().B().b("Read invalid user property value, ignoring it. appId", nkr.q(str));
                        str2 = str;
                    } else {
                        str2 = str;
                        try {
                            arrayList.add(new cns(str2, str3, string, j2, objH));
                        } catch (SQLiteException e) {
                            e = e;
                            zzj().B().c("Error querying user properties. appId", nkr.q(str2), e);
                            List<cns> list = Collections.EMPTY_LIST;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return list;
                        }
                    }
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    str = str2;
                }
            } finally {
            }
        } catch (SQLiteException e2) {
            e = e2;
            str2 = str;
        }
    }

    public final Map<Integer, com.google.android.gms.internal.measurement.d1> O0(String str) {
        p();
        i();
        ise.f(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = w().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, com.google.android.gms.internal.measurement.d1> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                ArrayMap arrayMap = new ArrayMap();
                do {
                    int i2 = cursorQuery.getInt(0);
                    try {
                        arrayMap.put(Integer.valueOf(i2), (com.google.android.gms.internal.measurement.d1) ((com.google.android.gms.internal.measurement.u1) ((d1.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.d1.T(), cursorQuery.getBlob(1))).zzag()));
                    } catch (IOException e) {
                        zzj().B().d("Failed to merge filter results. appId, audienceId, error", nkr.q(str), Integer.valueOf(i2), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().B().c("Database error querying filter results. appId", nkr.q(str), e2);
                Map<Integer, com.google.android.gms.internal.measurement.d1> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    @WorkerThread
    public final void P(vsq vsqVar) {
        T("events", vsqVar);
    }

    public final Map<Integer, List<com.google.android.gms.internal.measurement.e0>> P0(String str) {
        ise.f(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = w().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.e0>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.e0 e0Var = (com.google.android.gms.internal.measurement.e0) ((com.google.android.gms.internal.measurement.u1) ((e0.a) com.google.android.gms.measurement.internal.o.D(com.google.android.gms.internal.measurement.e0.K(), cursorQuery.getBlob(1))).zzag());
                        if (e0Var.S()) {
                            int i2 = cursorQuery.getInt(0);
                            List arrayList = (List) arrayMap.get(Integer.valueOf(i2));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap.put(Integer.valueOf(i2), arrayList);
                            }
                            arrayList.add(e0Var);
                        }
                    } catch (IOException e) {
                        zzj().B().c("Failed to merge filter. appId", nkr.q(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().B().c("Database error querying filters. appId", nkr.q(str), e2);
                Map<Integer, List<com.google.android.gms.internal.measurement.e0>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(bgr bgrVar, boolean z, boolean z2) {
        ise.l(bgrVar);
        i();
        p();
        String strK = bgrVar.k();
        ise.l(strK);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strK);
        if (!ems.a() || !b().o(cuq.d1)) {
            contentValues.put("app_instance_id", bgrVar.l());
        } else if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.b.O(strK).m(zzin.zza.ANALYTICS_STORAGE)) {
        }
        contentValues.put("gmp_app_id", bgrVar.p());
        if (!ems.a() || !b().o(cuq.d1) || this.b.O(strK).m(zzin.zza.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", bgrVar.r());
        }
        contentValues.put("last_bundle_index", Long.valueOf(bgrVar.D0()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(bgrVar.F0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(bgrVar.B0()));
        contentValues.put(DBTableConstants.ECGRecordTable.APPVERSION, bgrVar.n());
        contentValues.put("app_store", bgrVar.m());
        contentValues.put("gmp_version", Long.valueOf(bgrVar.x0()));
        contentValues.put("dev_cert_hash", Long.valueOf(bgrVar.r0()));
        contentValues.put("measurement_enabled", Boolean.valueOf(bgrVar.z()));
        contentValues.put("day", Long.valueOf(bgrVar.p0()));
        contentValues.put("daily_public_events_count", Long.valueOf(bgrVar.k0()));
        contentValues.put("daily_events_count", Long.valueOf(bgrVar.h0()));
        contentValues.put("daily_conversions_count", Long.valueOf(bgrVar.b0()));
        contentValues.put("config_fetched_time", Long.valueOf(bgrVar.Y()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(bgrVar.v0()));
        contentValues.put("app_version_int", Long.valueOf(bgrVar.S()));
        contentValues.put("firebase_instance_id", bgrVar.o());
        contentValues.put("daily_error_events_count", Long.valueOf(bgrVar.e0()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(bgrVar.n0()));
        contentValues.put("health_monitor_sample", bgrVar.q());
        contentValues.put("android_id", Long.valueOf(bgrVar.O()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(bgrVar.y()));
        contentValues.put("admob_app_id", bgrVar.i());
        contentValues.put("dynamite_version", Long.valueOf(bgrVar.t0()));
        if (!ems.a() || !b().o(cuq.d1) || this.b.O(strK).m(zzin.zza.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", bgrVar.t());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(bgrVar.B()));
        contentValues.put("target_os_version", Long.valueOf(bgrVar.H0()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(bgrVar.G0()));
        if (srs.a() && b().y(strK, cuq.C0)) {
            contentValues.put("ad_services_version", Integer.valueOf(bgrVar.a()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(bgrVar.V()));
        }
        if (tms.a() && b().y(strK, cuq.O0)) {
            contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(bgrVar.C()));
        }
        contentValues.put("npa_metadata_value", bgrVar.I0());
        if (oss.a() && b().y(strK, cuq.v0)) {
            f();
            if (lns.C0(strK)) {
                contentValues.put("bundle_delivery_index", Long.valueOf(bgrVar.z0()));
            }
        }
        if (oss.a() && b().y(strK, cuq.w0)) {
            contentValues.put("sgtm_preview_key", bgrVar.u());
        }
        contentValues.put("dma_consent_state", Integer.valueOf(bgrVar.J()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(bgrVar.D()));
        if (nls.a() && b().y(strK, cuq.X0)) {
            contentValues.put("serialized_npa_metadata", bgrVar.s());
        }
        List<String> listV = bgrVar.v();
        if (listV != null) {
            if (listV.isEmpty()) {
                zzj().G().b("Safelisted events should not be an empty list. appId", strK);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(Consistents.CONTACT_DOS, listV));
            }
        }
        if (mns.a() && b().o(cuq.f124r0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        if (b().o(cuq.a1)) {
            contentValues.put("unmatched_pfo", bgrVar.J0());
            contentValues.put("unmatched_uwa", bgrVar.K0());
        }
        try {
            SQLiteDatabase sQLiteDatabaseW = w();
            if (sQLiteDatabaseW.update("apps", contentValues, "app_id = ?", new String[]{strK}) == 0 && sQLiteDatabaseW.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzj().B().b("Failed to insert/update app (got -1). appId", nkr.q(strK));
            }
        } catch (SQLiteException e) {
            zzj().B().c("Error storing app. appId", nkr.q(strK), e);
        }
    }

    public final Map<Integer, List<Integer>> Q0(String str) {
        p();
        i();
        ise.f(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = w().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str, str});
                if (!cursorRawQuery.moveToFirst()) {
                    Map<Integer, List<Integer>> map = Collections.EMPTY_MAP;
                    cursorRawQuery.close();
                    return map;
                }
                do {
                    int i2 = cursorRawQuery.getInt(0);
                    List arrayList = (List) arrayMap.get(Integer.valueOf(i2));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        arrayMap.put(Integer.valueOf(i2), arrayList);
                    }
                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
                return arrayMap;
            } catch (SQLiteException e) {
                zzj().B().c("Database error querying scoped filters. appId", nkr.q(str), e);
                Map<Integer, List<Integer>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void R(String str, com.google.android.gms.measurement.internal.b bVar) {
        ise.l(str);
        ise.l(bVar);
        i();
        p();
        if (b().o(cuq.L0)) {
            zzin zzinVarK0 = K0(str);
            zzin zzinVar = zzin.c;
            if (zzinVarK0 == zzinVar) {
                v0(str, zzinVar);
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", bVar.j());
        U("consent_settings", "app_id", contentValues);
    }

    public final void R0(String str) {
        vsq vsqVarB0;
        L0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = w().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (vsqVarB0 = B0(str, string)) != null) {
                        T("events_snapshot", vsqVarB0);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            } catch (SQLiteException e) {
                zzj().B().c("Error creating snapshot. appId", nkr.q(str), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } finally {
        }
    }

    public final void S(String str, zzin zzinVar) {
        ise.l(str);
        ise.l(zzinVar);
        i();
        p();
        v0(str, K0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", zzinVar.z());
        U("consent_settings", "app_id", contentValues);
    }

    @WorkerThread
    public final void S0() {
        p();
        w().beginTransaction();
    }

    @WorkerThread
    public final void T(String str, vsq vsqVar) {
        ise.l(vsqVar);
        i();
        p();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", vsqVar.a);
        contentValues.put("name", vsqVar.b);
        contentValues.put("lifetime_count", Long.valueOf(vsqVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(vsqVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(vsqVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(vsqVar.g));
        contentValues.put("last_bundled_day", vsqVar.h);
        contentValues.put("last_sampled_complex_event_id", vsqVar.i);
        contentValues.put("last_sampling_rate", vsqVar.j);
        contentValues.put("current_session_count", Long.valueOf(vsqVar.e));
        Boolean bool = vsqVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (w().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().B().b("Failed to insert/update event aggregates (got -1). appId", nkr.q(vsqVar.a));
            }
        } catch (SQLiteException e) {
            zzj().B().c("Error storing event aggregates. appId", nkr.q(vsqVar.a), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(String str) throws Throwable {
        boolean z;
        vsq vsqVarZ0;
        List listSingletonList = Collections.singletonList("name");
        vsq vsqVarB0 = B0(str, "_f");
        vsq vsqVarB02 = B0(str, "_v");
        L0("events", str);
        boolean z2 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = w().query("events_snapshot", (String[]) listSingletonList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                if (vsqVarB0 != null) {
                    T("events", vsqVarB0);
                } else if (vsqVarB02 != null) {
                    T("events", vsqVarB02);
                }
                L0("events_snapshot", str);
                return;
            }
            boolean z3 = false;
            z = false;
            do {
                try {
                    String string = cursorQuery.getString(0);
                    if ("_f".equals(string)) {
                        z3 = true;
                    } else if ("_v".equals(string)) {
                        z = true;
                    }
                    if (string != null && (vsqVarZ0 = z0("events_snapshot", str, string)) != null) {
                        T("events", vsqVarZ0);
                    }
                } catch (SQLiteException e) {
                    e = e;
                    z2 = z3;
                    try {
                        zzj().B().c("Error querying snapshot. appId", nkr.q(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (!z2 && vsqVarB0 != null) {
                            T("events", vsqVarB0);
                        } else if (!z && vsqVarB02 != null) {
                            T("events", vsqVarB02);
                        }
                        L0("events_snapshot", str);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z2 && vsqVarB0 != null) {
                            T("events", vsqVarB0);
                        } else if (!z && vsqVarB02 != null) {
                            T("events", vsqVarB02);
                        }
                        L0("events_snapshot", str);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = z3;
                    if (cursorQuery != null) {
                    }
                    if (z2) {
                        if (!z) {
                            T("events", vsqVarB02);
                        }
                    }
                    L0("events_snapshot", str);
                    throw th;
                }
            } while (cursorQuery.moveToNext());
            cursorQuery.close();
            if (!z3 && vsqVarB0 != null) {
                T("events", vsqVarB0);
            } else if (!z && vsqVarB02 != null) {
                T("events", vsqVarB02);
            }
            L0("events_snapshot", str);
        } catch (SQLiteException e2) {
            e = e2;
            z = false;
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    @WorkerThread
    public final void U(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseW = w();
            if (contentValues.getAsString(str2) == null) {
                zzj().C().b("Value of the primary key is not set.", nkr.q(str2));
                return;
            }
            if (sQLiteDatabaseW.update(str, contentValues, str2 + " = ?", new String[]{r1}) == 0 && sQLiteDatabaseW.insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().B().c("Failed to insert/update table (got -1). key", nkr.q(str), nkr.q(str2));
            }
        } catch (SQLiteException e) {
            zzj().B().d("Error storing into table. key", nkr.q(str), nkr.q(str2), e);
        }
    }

    @WorkerThread
    public final void U0() {
        p();
        w().endTransaction();
    }

    @WorkerThread
    public final void V(String str, List<com.google.android.gms.internal.measurement.d0> list) {
        boolean z;
        boolean z2;
        ise.l(list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            d0.a aVarW = list.get(i2).w();
            if (aVarW.q() != 0) {
                for (int i3 = 0; i3 < aVarW.q(); i3++) {
                    e0.a aVarW2 = aVarW.t(i3).w();
                    e0.a aVar = (e0.a) ((u1.a) aVarW2.clone());
                    String strB = l0s.b(aVarW2.u());
                    if (strB != null) {
                        aVar.s(strB);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    for (int i4 = 0; i4 < aVarW2.q(); i4++) {
                        com.google.android.gms.internal.measurement.f0 f0VarT = aVarW2.t(i4);
                        String strA = u0s.a(f0VarT.K());
                        if (strA != null) {
                            aVar.r(i4, (com.google.android.gms.internal.measurement.f0) ((com.google.android.gms.internal.measurement.u1) f0VarT.w().q(strA).zzag()));
                            z2 = true;
                        }
                    }
                    if (z2) {
                        d0.a aVarR = aVarW.r(i3, aVar);
                        list.set(i2, (com.google.android.gms.internal.measurement.d0) ((com.google.android.gms.internal.measurement.u1) aVarR.zzag()));
                        aVarW = aVarR;
                    }
                }
            }
            if (aVarW.u() != 0) {
                for (int i5 = 0; i5 < aVarW.u(); i5++) {
                    com.google.android.gms.internal.measurement.g0 g0VarV = aVarW.v(i5);
                    String strA2 = p0s.a(g0VarV.J());
                    if (strA2 != null) {
                        aVarW = aVarW.s(i5, g0VarV.w().q(strA2));
                        list.set(i2, (com.google.android.gms.internal.measurement.d0) ((com.google.android.gms.internal.measurement.u1) aVarW.zzag()));
                    }
                }
            }
        }
        p();
        i();
        ise.f(str);
        ise.l(list);
        SQLiteDatabase sQLiteDatabaseW = w();
        sQLiteDatabaseW.beginTransaction();
        try {
            p();
            i();
            ise.f(str);
            SQLiteDatabase sQLiteDatabaseW2 = w();
            sQLiteDatabaseW2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseW2.delete("event_filters", "app_id=?", new String[]{str});
            for (com.google.android.gms.internal.measurement.d0 d0Var : list) {
                p();
                i();
                ise.f(str);
                ise.l(d0Var);
                if (d0Var.P()) {
                    int iL = d0Var.l();
                    Iterator<com.google.android.gms.internal.measurement.e0> it = d0Var.N().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().T()) {
                                zzj().G().c("Event filter with no ID. Audience definition ignored. appId, audienceId", nkr.q(str), Integer.valueOf(iL));
                                break;
                            }
                        } else {
                            Iterator<com.google.android.gms.internal.measurement.g0> it2 = d0Var.O().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().N()) {
                                        zzj().G().c("Property filter with no ID. Audience definition ignored. appId, audienceId", nkr.q(str), Integer.valueOf(iL));
                                        break;
                                    }
                                } else {
                                    Iterator<com.google.android.gms.internal.measurement.e0> it3 = d0Var.N().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!b0(str, iL, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<com.google.android.gms.internal.measurement.g0> it4 = d0Var.O().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!c0(str, iL, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        p();
                                        i();
                                        ise.f(str);
                                        SQLiteDatabase sQLiteDatabaseW3 = w();
                                        sQLiteDatabaseW3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iL)});
                                        sQLiteDatabaseW3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iL)});
                                    }
                                }
                            }
                        }
                    }
                } else {
                    zzj().G().b("Audience with no ID. appId", nkr.q(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.d0 d0Var2 : list) {
                arrayList.add(d0Var2.P() ? Integer.valueOf(d0Var2.l()) : null);
            }
            w0(str, arrayList);
            sQLiteDatabaseW.setTransactionSuccessful();
            sQLiteDatabaseW.endTransaction();
        } catch (Throwable th) {
            sQLiteDatabaseW.endTransaction();
            throw th;
        }
    }

    @WorkerThread
    public final void V0() {
        int iDelete;
        i();
        p();
        if (q0()) {
            long jA = n().e.a();
            long jElapsedRealtime = zzb().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > cuq.z.a(null).longValue()) {
                n().e.b(jElapsedRealtime);
                i();
                p();
                if (!q0() || (iDelete = w().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzb().currentTimeMillis()), String.valueOf(fkq.J())})) <= 0) {
                    return;
                }
                zzj().F().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void W(List<Long> list) throws SQLException {
        i();
        p();
        ise.l(list);
        ise.n(list.size());
        if (q0()) {
            String str = "(" + TextUtils.join(Consistents.CONTACT_DOS, list) + ")";
            if (t0("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                zzj().G().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                w().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                zzj().B().b("Error incrementing retry count. error", e);
            }
        }
    }

    @WorkerThread
    public final void W0() {
        p();
        w().setTransactionSuccessful();
    }

    @WorkerThread
    public final boolean X(com.google.android.gms.internal.measurement.c1 c1Var, boolean z) {
        i();
        p();
        ise.l(c1Var);
        ise.f(c1Var.F3());
        ise.r(c1Var.U0());
        V0();
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        if (c1Var.f3() < jCurrentTimeMillis - fkq.J() || c1Var.f3() > fkq.J() + jCurrentTimeMillis) {
            zzj().G().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", nkr.q(c1Var.F3()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(c1Var.f3()));
        }
        try {
            byte[] bArrC0 = j().c0(c1Var.j());
            zzj().F().b("Saving bundle, size", Integer.valueOf(bArrC0.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", c1Var.F3());
            contentValues.put("bundle_end_timestamp", Long.valueOf(c1Var.f3()));
            contentValues.put("data", bArrC0);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (c1Var.b1()) {
                contentValues.put("retry_count", Integer.valueOf(c1Var.m2()));
            }
            try {
                if (w().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                zzj().B().b("Failed to insert bundle (got -1). appId", nkr.q(c1Var.F3()));
                return false;
            } catch (SQLiteException e) {
                zzj().B().c("Error storing bundle. appId", nkr.q(c1Var.F3()), e);
                return false;
            }
        } catch (IOException e2) {
            zzj().B().c("Data loss. Failed to serialize bundle. appId", nkr.q(c1Var.F3()), e2);
            return false;
        }
    }

    public final boolean X0() {
        return t0("select count(1) > 0 from raw_events", null) != 0;
    }

    @WorkerThread
    public final boolean Y(zzac zzacVar) {
        ise.l(zzacVar);
        i();
        p();
        String str = zzacVar.zza;
        ise.l(str);
        if (D0(str, zzacVar.zzc.zza) == null && t0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, zzacVar.zzb);
        contentValues.put("name", zzacVar.zzc.zza);
        O(contentValues, "value", ise.l(zzacVar.zzc.zza()));
        contentValues.put("active", Boolean.valueOf(zzacVar.zze));
        contentValues.put("trigger_event_name", zzacVar.zzf);
        contentValues.put("trigger_timeout", Long.valueOf(zzacVar.zzh));
        f();
        contentValues.put("timed_out_event", lns.l0(zzacVar.zzg));
        contentValues.put("creation_timestamp", Long.valueOf(zzacVar.zzd));
        f();
        contentValues.put("triggered_event", lns.l0(zzacVar.zzi));
        contentValues.put("triggered_timestamp", Long.valueOf(zzacVar.zzc.zzb));
        contentValues.put("time_to_live", Long.valueOf(zzacVar.zzj));
        f();
        contentValues.put("expired_event", lns.l0(zzacVar.zzk));
        try {
            if (w().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert/update conditional user property (got -1)", nkr.q(str));
            return true;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing conditional user property", nkr.q(str), e);
            return true;
        }
    }

    public final boolean Y0() {
        return t0("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean Z(rqq rqqVar, long j2, boolean z) {
        i();
        p();
        ise.l(rqqVar);
        ise.f(rqqVar.a);
        byte[] bArrJ = j().z(rqqVar).j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", rqqVar.a);
        contentValues.put("name", rqqVar.b);
        contentValues.put("timestamp", Long.valueOf(rqqVar.d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", bArrJ);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (w().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert raw event (got -1). appId", nkr.q(rqqVar.a));
            return false;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing raw event. appId", nkr.q(rqqVar.a), e);
            return false;
        }
    }

    public final boolean Z0() {
        return t0("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    @WorkerThread
    public final boolean a0(cns cnsVar) {
        ise.l(cnsVar);
        i();
        p();
        if (D0(cnsVar.a, cnsVar.c) == null) {
            if (lns.G0(cnsVar.c)) {
                if (t0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{cnsVar.a}) >= b().l(cnsVar.a, cuq.H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(cnsVar.c) && t0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{cnsVar.a, cnsVar.b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", cnsVar.a);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, cnsVar.b);
        contentValues.put("name", cnsVar.c);
        contentValues.put("set_timestamp", Long.valueOf(cnsVar.d));
        O(contentValues, "value", cnsVar.e);
        try {
            if (w().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert/update user property (got -1). appId", nkr.q(cnsVar.a));
            return true;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing user property. appId", nkr.q(cnsVar.a), e);
            return true;
        }
    }

    @WorkerThread
    public final boolean b0(String str, int i2, com.google.android.gms.internal.measurement.e0 e0Var) {
        p();
        i();
        ise.f(str);
        ise.l(e0Var);
        if (e0Var.N().isEmpty()) {
            zzj().G().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", nkr.q(str), Integer.valueOf(i2), String.valueOf(e0Var.T() ? Integer.valueOf(e0Var.J()) : null));
            return false;
        }
        byte[] bArrJ = e0Var.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", e0Var.T() ? Integer.valueOf(e0Var.J()) : null);
        contentValues.put("event_name", e0Var.N());
        contentValues.put("session_scoped", e0Var.U() ? Boolean.valueOf(e0Var.R()) : null);
        contentValues.put("data", bArrJ);
        try {
            if (w().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert event filter (got -1). appId", nkr.q(str));
            return true;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing event filter. appId", nkr.q(str), e);
            return false;
        }
    }

    @WorkerThread
    public final boolean c0(String str, int i2, com.google.android.gms.internal.measurement.g0 g0Var) {
        p();
        i();
        ise.f(str);
        ise.l(g0Var);
        if (g0Var.J().isEmpty()) {
            zzj().G().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", nkr.q(str), Integer.valueOf(i2), String.valueOf(g0Var.N() ? Integer.valueOf(g0Var.l()) : null));
            return false;
        }
        byte[] bArrJ = g0Var.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", g0Var.N() ? Integer.valueOf(g0Var.l()) : null);
        contentValues.put("property_name", g0Var.J());
        contentValues.put("session_scoped", g0Var.O() ? Boolean.valueOf(g0Var.M()) : null);
        contentValues.put("data", bArrJ);
        try {
            if (w().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert property filter (got -1). appId", nkr.q(str));
            return false;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing property filter. appId", nkr.q(str), e);
            return false;
        }
    }

    public final boolean d0(String str, Bundle bundle) {
        i();
        p();
        byte[] bArrJ = j().z(new rqq(this.a, "", str, "dep", 0L, 0L, bundle)).j();
        zzj().F().c("Saving default event parameters, appId, data size", d().c(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrJ);
        try {
            if (w().insertWithOnConflict("default_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert default event parameters (got -1). appId", nkr.q(str));
            return false;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing default event parameters. appId", nkr.q(str), e);
            return false;
        }
    }

    @WorkerThread
    public final boolean e0(String str, zzmu zzmuVar) {
        i();
        p();
        ise.l(zzmuVar);
        ise.f(str);
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        if (zzmuVar.zzb < jCurrentTimeMillis - fkq.J() || zzmuVar.zzb > fkq.J() + jCurrentTimeMillis) {
            zzj().G().d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", nkr.q(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzmuVar.zzb));
        }
        zzj().F().a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zzmuVar.zza);
        contentValues.put("source", Integer.valueOf(zzmuVar.zzc));
        contentValues.put("timestamp_millis", Long.valueOf(zzmuVar.zzb));
        try {
            if (w().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert trigger URI (got -1). appId", nkr.q(str));
            return false;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing trigger URI. appId", nkr.q(str), e);
            return false;
        }
    }

    public final boolean f0(String str, Long l2, long j2, com.google.android.gms.internal.measurement.y0 y0Var) {
        i();
        p();
        ise.l(y0Var);
        ise.f(str);
        ise.l(l2);
        byte[] bArrJ = y0Var.j();
        zzj().F().c("Saving complex main event, appId, data size", d().c(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrJ);
        try {
            if (w().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().B().b("Failed to insert complex main event (got -1). appId", nkr.q(str));
            return false;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing complex main event. appId", nkr.q(str), e);
            return false;
        }
    }

    @WorkerThread
    public final long r0(String str) {
        ise.f(str);
        i();
        p();
        return B("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    @Override // com.oplus.aiunit.vision.mls
    public final boolean s() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    public final long s0(String str, String str2) {
        long jB;
        ise.f(str);
        ise.f(str2);
        i();
        p();
        SQLiteDatabase sQLiteDatabaseW = w();
        sQLiteDatabaseW.beginTransaction();
        long j2 = 0;
        try {
            try {
                jB = B("select " + str2 + " from app2 where app_id=?", new String[]{str}, -1L);
                if (jB == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseW.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        zzj().B().c("Failed to insert column (got -1). appId", nkr.q(str), str2);
                        return -1L;
                    }
                    jB = 0;
                }
            } finally {
                sQLiteDatabaseW.endTransaction();
            }
        } catch (SQLiteException e) {
            e = e;
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str);
            contentValues2.put(str2, Long.valueOf(1 + jB));
            if (sQLiteDatabaseW.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                zzj().B().c("Failed to update column (got 0). appId", nkr.q(str), str2);
                return -1L;
            }
            sQLiteDatabaseW.setTransactionSuccessful();
            return jB;
        } catch (SQLiteException e2) {
            long j3 = jB;
            e = e2;
            j2 = j3;
            zzj().B().d("Error inserting column. appId", nkr.q(str), str2, e);
            return j2;
        }
    }

    public final long t() {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = w().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                zzj().B().b("Error querying raw events", e);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final long t0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = w().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                zzj().B().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final long u() {
        return B("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009c, code lost:
    
        zzj().B().b("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0108  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<cns> u0(String str, String str2, String str3) {
        rnq rnqVar;
        String string;
        ise.f(str);
        i();
        p();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str4 = str;
                arrayList2.add(str4);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    string = str2;
                } else {
                    string = str2;
                    try {
                        arrayList2.add(string);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e) {
                        e = e;
                        rnqVar = this;
                        rnqVar.zzj().B().d("(2)Error querying user properties", nkr.q(str), string, e);
                        List<cns> list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb.append(" and name glob ?");
                }
                cursorQuery = w().query("user_attributes", new String[]{"name", "set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, sb.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    if (arrayList.size() >= 1000) {
                        break;
                    }
                    String string2 = cursorQuery.getString(0);
                    long j2 = cursorQuery.getLong(1);
                    rnqVar = this;
                    try {
                        Object objH = rnqVar.H(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objH == null) {
                            rnqVar.zzj().B().d("(2)Read invalid user property value, ignoring it", nkr.q(str4), string, str3);
                        } else {
                            arrayList.add(new cns(str4, string, string2, j2, objH));
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        str4 = str;
                    } catch (SQLiteException e2) {
                        e = e2;
                        rnqVar.zzj().B().d("(2)Error querying user properties", nkr.q(str), string, e);
                        List<cns> list2 = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list2;
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            rnqVar = this;
            string = str2;
        }
    }

    @WorkerThread
    public final long v() {
        return B("select max(timestamp) from raw_events", null, 0L);
    }

    public final void v0(String str, zzin zzinVar) {
        ise.l(str);
        ise.l(zzinVar);
        i();
        p();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzinVar.z());
        contentValues.put("consent_source", Integer.valueOf(zzinVar.b()));
        U("consent_settings", "app_id", contentValues);
    }

    @VisibleForTesting
    @WorkerThread
    public final SQLiteDatabase w() {
        i();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e) {
            this.zzj().G().b("Error opening database", e);
            throw e;
        }
    }

    public final boolean w0(String str, List<Integer> list) {
        ise.f(str);
        p();
        i();
        SQLiteDatabase sQLiteDatabaseW = w();
        try {
            long jT0 = t0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, b().q(str, cuq.G)));
            if (jT0 <= iMax) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Integer num = list.get(i2);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String str2 = "(" + TextUtils.join(Consistents.CONTACT_DOS, arrayList) + ")";
            StringBuilder sb = new StringBuilder("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb.append(str2);
            sb.append(" order by rowid desc limit -1 offset ?)");
            return sQLiteDatabaseW.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(iMax)}) > 0;
        } catch (SQLiteException e) {
            zzj().B().c("Database error querying filters. appId", nkr.q(str), e);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String x() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseW = w();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseW.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e) {
                    e = e;
                    this.zzj().B().b("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r1 = sQLiteDatabaseW;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
            }
            throw th;
        }
    }

    public final long x0(String str) {
        ise.f(str);
        return B("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    @WorkerThread
    public final int y(String str, String str2) {
        ise.f(str);
        ise.f(str2);
        i();
        p();
        try {
            return w().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.zzj().B().d("Error deleting conditional property", nkr.q(str), this.d().g(str2), e);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzac y0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        ise.f(str);
        ise.f(str2);
        i();
        p();
        Cursor cursor = null;
        try {
            cursorQuery = w().query("conditional_properties", new String[]{TtmlNode.ATTR_TTS_ORIGIN, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objH = H(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    com.google.android.gms.measurement.internal.o oVarJ = j();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzbf> creator = zzbf.CREATOR;
                    zzbf zzbfVar = (zzbf) oVarJ.y(blob, creator);
                    str3 = str2;
                    try {
                        zzac zzacVar = new zzac(str, str4, new zzno(str3, cursorQuery.getLong(8), objH, str4), cursorQuery.getLong(6), z, string2, zzbfVar, j2, (zzbf) j().y(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (zzbf) j().y(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            zzj().B().c("Got multiple records for conditional property, expected one", nkr.q(str), d().g(str3));
                        }
                        cursorQuery.close();
                        return zzacVar;
                    } catch (SQLiteException e) {
                        e = e;
                        zzj().B().d("Error querying conditional property", nkr.q(str), d().g(str3), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
            }
            throw th;
        }
    }

    public final long z(com.google.android.gms.internal.measurement.c1 c1Var) throws NoSuchAlgorithmException, IOException {
        i();
        p();
        ise.l(c1Var);
        ise.f(c1Var.F3());
        byte[] bArrJ = c1Var.j();
        long jV = j().v(bArrJ);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", c1Var.F3());
        contentValues.put("metadata_fingerprint", Long.valueOf(jV));
        contentValues.put("metadata", bArrJ);
        try {
            w().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jV;
        } catch (SQLiteException e) {
            zzj().B().c("Error storing raw event metadata. appId", nkr.q(c1Var.F3()), e);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vsq z0(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        Boolean boolValueOf;
        ise.f(str2);
        ise.f(str3);
        i();
        p();
        CursorUtil.AnonymousClass2 anonymousClass2 = 0;
        try {
            try {
                cursorQuery = w().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    vsq vsqVar = new vsq(str2, str3, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        zzj().B().b("Got multiple records for event aggregates, expected one. appId", nkr.q(str2));
                    }
                    cursorQuery.close();
                    return vsqVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().B().d("Error querying events. appId", nkr.q(str2), d().c(str3), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                anonymousClass2 = "current_bundle_count";
                if (anonymousClass2 != 0) {
                    anonymousClass2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (anonymousClass2 != 0) {
            }
            throw th;
        }
    }
}
