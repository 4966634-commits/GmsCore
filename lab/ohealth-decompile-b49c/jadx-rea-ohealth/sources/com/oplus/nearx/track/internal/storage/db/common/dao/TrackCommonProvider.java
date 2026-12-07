package com.oplus.nearx.track.internal.storage.db.common.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.oplus.aiunit.vision.fpn;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.y32;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJQ\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\"\u0010!J\u001b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010!J\u001b\u0010$\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b$\u0010!J\u0011\u0010%\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "<init>", "()V", "", HttpHeaders.METHOD, "arg", "Landroid/os/Bundle;", "extras", NotificationCompat.CATEGORY_CALL, "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/ContentValues;", "values", "insert", "(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "d", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "f", "b", "e", "c", "()Landroid/os/Bundle;", "Lcom/oplus/aiunit/vision/fpn;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/fpn;", "commonDao", "k", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackCommonProvider extends BaseStorageProvider {
    public static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackCommonProvider.class), "commonDao", "getCommonDao()Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonDao;"))};

    /* renamed from: i, reason: from kotlin metadata */
    public final Lazy commonDao = LazyKt.lazy(new Function0<fpn>() { // from class: com.oplus.nearx.track.internal.storage.db.common.dao.TrackCommonProvider$commonDao$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final fpn invoke() {
            return TrackCommonDbManager.f.e();
        }
    });

    public final fpn a() {
        Lazy lazy = this.commonDao;
        KProperty kProperty = j[0];
        return (fpn) lazy.getValue();
    }

    public final Bundle b(Bundle extras) {
        if (extras == null) {
            return null;
        }
        long jE = y32.e(extras, "appId", 0L, 2, null);
        Logger.b(upn.b(), "TrackCommonProvider", "queryAppConfig: appId=" + jE, null, null, 12, null);
        AppConfig appConfigE = a().e(jE);
        if (appConfigE == null) {
            return null;
        }
        String string = AppConfig.INSTANCE.b(appConfigE).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "AppConfig.toJson(appConfig).toString()");
        Logger.b(upn.b(), "TrackCommonProvider", "queryAppConfig: result=" + string, null, null, 12, null);
        Bundle bundle = new Bundle();
        bundle.putString("appConfig", string);
        return bundle;
    }

    public final Bundle c() {
        Long[] lArrB = a().b();
        if (lArrB == null) {
            return null;
        }
        Logger.b(upn.b(), "TrackCommonProvider", "queryAppIds: result=" + lArrB, null, null, 12, null);
        Bundle bundle = new Bundle();
        bundle.putLongArray("appIdsArray", ArraysKt.toLongArray(lArrB));
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    @Override // android.content.ContentProvider
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle call(@NotNull String method, @Nullable String arg, @Nullable Bundle extras) {
        Object objM4889constructorimpl;
        Bundle bundleC;
        Intrinsics.checkParameterIsNotNull(method, "method");
        try {
            Result.Companion companion = Result.INSTANCE;
            switch (method.hashCode()) {
                case -1780173889:
                    if (!method.equals("queryAppIds")) {
                        bundleC = null;
                        break;
                    } else {
                        bundleC = c();
                        break;
                    }
                case -959330362:
                    if (method.equals("saveAppConfig")) {
                        bundleC = d(extras);
                        break;
                    }
                    break;
                case 550846644:
                    if (method.equals("saveAppIds")) {
                        bundleC = e(extras);
                        break;
                    }
                    break;
                case 934180059:
                    if (method.equals("queryAppConfig")) {
                        bundleC = b(extras);
                        break;
                    }
                    break;
                case 954815054:
                    if (method.equals("saveCustomHead")) {
                        bundleC = f(extras);
                        break;
                    }
                    break;
                default:
                    bundleC = null;
                    break;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(bundleC);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bundle) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Bundle d(Bundle extras) {
        String strG;
        if (extras != null && (strG = y32.g(extras, "appConfig")) != null) {
            Logger.b(upn.b(), "TrackCommonProvider", "saveAppConfig: appConfigJson=" + strG, null, null, 12, null);
            AppConfig appConfigA = AppConfig.INSTANCE.a(strG);
            if (appConfigA != null) {
                a().c(appConfigA);
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(@NotNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }

    public final Bundle e(Bundle extras) {
        String strG;
        if (extras != null && (strG = y32.g(extras, "appIds")) != null) {
            Logger.b(upn.b(), "TrackCommonProvider", "saveAppIds: appIdsJson=" + strG, null, null, 12, null);
            AppIds appIdsA = AppIds.INSTANCE.a(strG);
            if (appIdsA != null) {
                a().a(appIdsA);
            }
        }
        return null;
    }

    public final Bundle f(Bundle extras) {
        String strG;
        if (extras != null && (strG = y32.g(extras, "appConfig")) != null) {
            Logger.b(upn.b(), "TrackCommonProvider", "saveCustomHead: appConfigJson=" + strG, null, null, 12, null);
            AppConfig appConfigA = AppConfig.INSTANCE.a(strG);
            if (appConfigA != null) {
                a().d(appConfigA);
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NotNull Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NotNull Uri uri, @Nullable ContentValues values) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NotNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NotNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }
}
