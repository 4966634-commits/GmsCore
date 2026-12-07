package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/gpn;", "Lcom/oplus/aiunit/vision/fpn;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "appConfig", "", "c", "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;)V", "d", "", "appId", "e", "(J)Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;", "appIds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;)V", "", "b", "()[Ljava/lang/Long;", "Landroid/content/Context;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class gpn implements fpn {

    /* renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public gpn(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
    }

    @Override // com.oplus.aiunit.vision.fpn
    public void a(@NotNull AppIds appIds) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = epn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putString("appIds", AppIds.INSTANCE.b(appIds).toString());
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "saveAppIds", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "TrackCommonDaoRemoteProxy", "saveAppIds: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.fpn
    @Nullable
    public Long[] b() {
        long[] jArrC;
        try {
            Result.Companion companion = Result.INSTANCE;
            Bundle bundleCall = this.context.getContentResolver().call(epn.INSTANCE.a(), "queryAppIds", (String) null, (Bundle) null);
            if (bundleCall == null || (jArrC = y32.c(bundleCall, "appIdsArray")) == null) {
                return null;
            }
            return ArraysKt.toTypedArray(jArrC);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackCommonDaoRemoteProxy", "queryAppIds: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.fpn
    public void c(@NotNull AppConfig appConfig) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = epn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putString("appConfig", AppConfig.INSTANCE.b(appConfig).toString());
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "saveAppConfig", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "TrackCommonDaoRemoteProxy", "saveAppConfig: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.fpn
    public void d(@NotNull AppConfig appConfig) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = epn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putString("appConfig", AppConfig.INSTANCE.b(appConfig).toString());
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "saveCustomHead", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "TrackCommonDaoRemoteProxy", "saveCustomHead: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.fpn
    @Nullable
    public AppConfig e(long appId) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = epn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", appId);
            Bundle bundleCall = contentResolver.call(uriA, "queryAppConfig", (String) null, bundle);
            if (bundleCall != null) {
                Intrinsics.checkExpressionValueIsNotNull(bundleCall, "context.contentResolver.…        }) ?: return null");
                String strG = y32.g(bundleCall, "appConfig");
                if (strG != null) {
                    return AppConfig.INSTANCE.a(strG);
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackCommonDaoRemoteProxy", "queryAppConfig: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return null;
        }
    }
}
