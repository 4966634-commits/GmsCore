package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/g11;", "Lcom/oplus/aiunit/vision/f11;", "", "appId", "Landroid/content/Context;", "context", "<init>", "(JLandroid/content/Context;)V", "eventTime", "createNum", "", "uploadType", "", "b", "(JJI)V", "uploadNum", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceCompleteness;", "g", "()Ljava/util/List;", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", "d", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceHashCompleteness;", "f", "Lcom/oplus/aiunit/vision/ap9;", "balanceList", "e", "(Ljava/util/List;)V", "c", "()V", "J", "Landroid/content/Context;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class g11 implements f11 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context context;

    public g11(long j, @NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.appId = j;
        this.context = context;
    }

    @Override // com.oplus.aiunit.vision.f11
    public void a(long eventTime, long uploadNum, int uploadType) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putLong("eventTime", eventTime);
            bundle.putLong("num", uploadNum);
            bundle.putInt("uploadType", uploadType);
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "insertBalanceUploadCount", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] insertBalanceUploadCount: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.f11
    public void b(long eventTime, long createNum, int uploadType) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putLong("eventTime", eventTime);
            bundle.putLong("num", createNum);
            bundle.putInt("uploadType", uploadType);
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "insertBalanceCreateCount", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] insertBalanceCreateCount: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.f11
    public void c() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "cleanOverdueBalance", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] cleanOverdueBalance: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.f11
    @Nullable
    public List<BalanceRealtimeCompleteness> d() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            Bundle bundleCall = contentResolver.call(uriA, "queryBalanceRCompleteness", (String) null, bundle);
            if (bundleCall != null) {
                Intrinsics.checkExpressionValueIsNotNull(bundleCall, "context.contentResolver.…        }) ?: return null");
                ArrayList<String> arrayListF = y32.f(bundleCall, "queryBalanceRCompletenessData");
                if (arrayListF != null && !arrayListF.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = arrayListF.iterator();
                    while (it.hasNext()) {
                        BalanceRealtimeCompleteness balanceRealtimeCompletenessC = h11.a.c((String) it.next());
                        if (balanceRealtimeCompletenessC != null) {
                            arrayList.add(balanceRealtimeCompletenessC);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.d(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] queryBalanceRCompleteness: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.f11
    public void e(@Nullable List<? extends ap9> balanceList) {
        Object objM4889constructorimpl;
        List<? extends ap9> list = balanceList;
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<T> it = balanceList.iterator();
            while (it.hasNext()) {
                arrayList.add(h11.a.f((ap9) it.next()).toString());
            }
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putStringArrayList("balanceList", arrayList);
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "removeBalance", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] removeBalance: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.f11
    @Nullable
    public List<BalanceHashCompleteness> f() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            Bundle bundleCall = contentResolver.call(uriA, "queryBalanceHashCompleteness", (String) null, bundle);
            if (bundleCall != null) {
                Intrinsics.checkExpressionValueIsNotNull(bundleCall, "context.contentResolver.…        }) ?: return null");
                ArrayList<String> arrayListF = y32.f(bundleCall, "queryBalanceHashCompletenessData");
                if (arrayListF != null && !arrayListF.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = arrayListF.iterator();
                    while (it.hasNext()) {
                        BalanceHashCompleteness balanceHashCompletenessA = h11.a.a((String) it.next());
                        if (balanceHashCompletenessA != null) {
                            arrayList.add(balanceHashCompletenessA);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.d(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] queryBalanceHashCompleteness: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.f11
    @Nullable
    public List<BalanceCompleteness> g() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = e11.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            Bundle bundleCall = contentResolver.call(uriA, "queryBalanceCompleteness", (String) null, bundle);
            if (bundleCall != null) {
                Intrinsics.checkExpressionValueIsNotNull(bundleCall, "context.contentResolver.…        }) ?: return null");
                ArrayList<String> arrayListF = y32.f(bundleCall, "queryBalanceCompletenessData");
                if (arrayListF != null && !arrayListF.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = arrayListF.iterator();
                    while (it.hasNext()) {
                        BalanceCompleteness balanceCompletenessB = h11.a.b((String) it.next());
                        if (balanceCompletenessB != null) {
                            arrayList.add(balanceCompletenessB);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.d(upn.b(), "Track.BalanceEventDaoProviderImpl", "appId=[" + this.appId + "] queryBalanceCompleteness: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return null;
        }
    }
}
