package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.upload.TrackUploadTask;
import com.oplus.nearx.track.internal.upload.TrackUploadWithTrackBeanTask;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import com.oplus.nearx.track.internal.utils.ProcessUtil;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001\u0015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010$J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010$J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010$J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010$J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010,R\u001a\u00102\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\b0\u00101R\u001a\u00107\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010=¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/yrn;", "Lcom/oplus/aiunit/vision/nx9;", "", "appId", "Lcom/oplus/aiunit/vision/mpn;", "trackEventDao", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "<init>", "(JLcom/oplus/aiunit/vision/mpn;Lcom/oplus/aiunit/vision/nv9;)V", "", DataCollection.COUNT, "uploadType", "dataType", "", "b", "(III)V", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "trackBean", "c", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "num", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JIII)V", CmcdData.OBJECT_TYPE_MANIFEST, "(J)V", "f", "(II)V", "flushAll", "()V", "e", "d", TtmlNode.TAG_P, "(JLcom/oplus/nearx/track/internal/record/TrackBean;)V", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "n", "o", CmcdData.STREAM_TYPE_LIVE, "j", "k", "", CmcdData.STREAMING_FORMAT_SS, "()Z", "g", "Lcom/oplus/aiunit/vision/kvp;", "Lcom/oplus/aiunit/vision/kvp;", "r", "()Lcom/oplus/aiunit/vision/kvp;", "worker", "Lcom/oplus/aiunit/vision/erf;", "Lcom/oplus/aiunit/vision/erf;", "q", "()Lcom/oplus/aiunit/vision/erf;", "realTimeWorker", "Landroid/content/Context;", "Landroid/content/Context;", "context", "J", "Lcom/oplus/aiunit/vision/mpn;", "Lcom/oplus/aiunit/vision/nv9;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class yrn implements nx9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final kvp worker;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final erf realTimeWorker;

    /* renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: e, reason: from kotlin metadata */
    public final mpn trackEventDao;

    /* renamed from: f, reason: from kotlin metadata */
    public final nv9 remoteConfigManager;

    public yrn(long j, @NotNull mpn trackEventDao, @NotNull nv9 remoteConfigManager) {
        Intrinsics.checkParameterIsNotNull(trackEventDao, "trackEventDao");
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        this.appId = j;
        this.trackEventDao = trackEventDao;
        this.remoteConfigManager = remoteConfigManager;
        this.worker = new kvp(j, this);
        this.realTimeWorker = new erf(j, this);
        this.context = pf8.m.c();
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void a(@NotNull TrackBean trackBean) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + this.appId + "] trackBean=[" + trackBean + "] uploadWithTrackBean isMainProcess=" + ProcessUtil.d.g() + ", enableUploadProcess =" + pf8.m.e(), null, null, 12, null);
        if (s()) {
            int data_type = trackBean.getData_type();
            long j = this.appId;
            xrn xrnVar = xrn.a;
            new TrackUploadWithTrackBeanTask(j, xrnVar.b(data_type, this.remoteConfigManager), xrnVar.a(data_type), trackBean, this.remoteConfigManager).d();
        }
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void b(int count, int uploadType, int dataType) {
        Logger loggerB = upn.b();
        StringBuilder sb = new StringBuilder();
        sb.append("appId=[");
        sb.append(this.appId);
        sb.append("] flushChecked count=");
        sb.append(count);
        sb.append(", uploadType=");
        sb.append(uploadType);
        sb.append(", dataType=");
        sb.append(dataType);
        sb.append(", enableUploadProcess=");
        pf8 pf8Var = pf8.m;
        sb.append(pf8Var.e());
        Logger.b(loggerB, "TrackUploadManager", sb.toString(), null, null, 12, null);
        if (!pf8Var.e()) {
            i(this.appId, count, uploadType, dataType);
            return;
        }
        if (uploadType == UploadType.REALTIME.getUploadType()) {
            this.realTimeWorker.c(dataType);
            return;
        }
        if (uploadType == UploadType.HASH.getUploadType()) {
            if (count >= this.remoteConfigManager.s()) {
                this.worker.g(dataType);
                return;
            } else {
                this.worker.f(this.remoteConfigManager.c(), dataType);
                return;
            }
        }
        if (count >= this.remoteConfigManager.q()) {
            this.worker.i(dataType);
        } else {
            this.worker.h(this.remoteConfigManager.f(), dataType);
        }
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void c(@NotNull TrackBean trackBean) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        if (!pf8.m.e()) {
            p(this.appId, trackBean);
        } else if (trackBean.getUpload_type() == UploadType.REALTIME.getUploadType()) {
            this.realTimeWorker.d(trackBean);
        } else {
            this.worker.e(trackBean);
        }
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void d() {
        this.worker.d();
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void e() {
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + this.appId + "] flushCache isMainProcess=" + ProcessUtil.d.g() + ", enableUploadProcess =" + pf8.m.e(), null, null, 12, null);
        if (s() && g()) {
            l(DataType.BIZ.getDataType());
            l(DataType.TECH.getDataType());
        }
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void f(int uploadType, int dataType) {
        Logger loggerB = upn.b();
        StringBuilder sb = new StringBuilder();
        sb.append("appId=[");
        sb.append(this.appId);
        sb.append("] dataType=[");
        sb.append(dataType);
        sb.append("] flush isMainProcess=");
        sb.append(ProcessUtil.d.g());
        sb.append(", enableUploadProcess =");
        pf8 pf8Var = pf8.m;
        sb.append(pf8Var.e());
        sb.append(", uploadType=");
        sb.append(uploadType);
        Logger.b(loggerB, "TrackUploadManager", sb.toString(), null, null, 12, null);
        if (s() && g()) {
            if (uploadType == UploadType.REALTIME.getUploadType()) {
                l(dataType);
                return;
            }
            if (uploadType == UploadType.HASH.getUploadType()) {
                this.realTimeWorker.c(dataType);
                j(dataType);
                if (NetworkUtil.c.e(pf8Var.c())) {
                    k(dataType);
                    return;
                }
                return;
            }
            if (uploadType == UploadType.TIMING.getUploadType()) {
                this.realTimeWorker.c(dataType);
                n(dataType);
                if (NetworkUtil.c.e(pf8Var.c())) {
                    o(dataType);
                    return;
                }
                return;
            }
            Logger.r(upn.b(), "TrackUploadManager", "uploadType=[" + uploadType + "] is error", null, null, 12, null);
        }
    }

    @Override // com.oplus.aiunit.vision.nx9
    public void flushAll() {
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + this.appId + "] flushAll isMainProcess=" + ProcessUtil.d.g() + ", enableUploadProcess =" + pf8.m.e(), null, null, 12, null);
        if (s() && g()) {
            h(DataType.BIZ.getDataType());
            h(DataType.TECH.getDataType());
        }
    }

    public final boolean g() {
        if (pf8.m.e()) {
            return true;
        }
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + this.appId + "] not allow upload in this process, it will be execute in main process", null, null, 12, null);
        m(this.appId);
        return false;
    }

    public final void h(int dataType) {
        this.realTimeWorker.c(dataType);
        n(dataType);
        j(dataType);
        if (NetworkUtil.c.e(pf8.m.c())) {
            o(dataType);
            k(dataType);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void i(long appId, int num, int uploadType, int dataType) {
        Object objM4889constructorimpl;
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + appId + "] flushCheckRemote count=" + num + ", uploadType=" + uploadType + ", dataType=" + dataType + " enableUploadProcess=" + pf8.m.e(), null, null, 12, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", appId);
            bundle.putInt("num", num);
            bundle.putInt("uploadType", uploadType);
            bundle.putInt("dataType", dataType);
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "flushCheck", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "TrackUploadManager", "appId=[" + appId + "] dataType=[" + dataType + "] flushCheckRemote: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    public final void j(int dataType) {
        new TrackUploadTask(this.appId, UploadType.HASH.getUploadType(), dataType, EventNetType.NET_TYPE_ALL_NET, this.trackEventDao, this.remoteConfigManager).j();
    }

    public final void k(int dataType) {
        new TrackUploadTask(this.appId, UploadType.HASH.getUploadType(), dataType, EventNetType.NET_TYPE_WIFI, this.trackEventDao, this.remoteConfigManager).j();
    }

    public final void l(int dataType) {
        new TrackUploadTask(this.appId, UploadType.REALTIME.getUploadType(), dataType, EventNetType.NET_TYPE_ALL_NET, this.trackEventDao, this.remoteConfigManager).j();
    }

    @VisibleForTesting(otherwise = 2)
    public final void m(long appId) {
        Object objM4889constructorimpl;
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + appId + "] flushRemote", null, null, 12, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", appId);
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "flush", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "TrackUploadManager", "appId=[" + appId + "] flushRemote: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    public final void n(int dataType) {
        new TrackUploadTask(this.appId, UploadType.TIMING.getUploadType(), dataType, EventNetType.NET_TYPE_ALL_NET, this.trackEventDao, this.remoteConfigManager).j();
    }

    public final void o(int dataType) {
        new TrackUploadTask(this.appId, UploadType.TIMING.getUploadType(), dataType, EventNetType.NET_TYPE_WIFI, this.trackEventDao, this.remoteConfigManager).j();
    }

    public final void p(long appId, TrackBean trackBean) {
        Object objM4889constructorimpl;
        Logger.b(upn.b(), "TrackUploadManager", "appId=[" + appId + "] flushWithTrackBeanRemote trackBean=" + trackBean + " enableUploadProcess=" + pf8.m.e(), null, null, 12, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", appId);
            bundle.putString("trackBean", TrackBean.INSTANCE.e(trackBean).toString());
            objM4889constructorimpl = Result.m4889constructorimpl(contentResolver.call(uriA, "flushWithTrackBean", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "TrackUploadManager", "appId=[" + appId + "] trackBean=[" + trackBean + "] flushWithTrackBeanRemote: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
        }
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final erf getRealTimeWorker() {
        return this.realTimeWorker;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final kvp getWorker() {
        return this.worker;
    }

    public final boolean s() {
        pf8 pf8Var = pf8.m;
        boolean z = pf8Var.k() && NetworkUtil.c.d(pf8Var.c());
        if (!z) {
            Logger.b(upn.b(), "UploadTaskStart", "appId=[" + this.appId + "], flush isCanUpload:" + z, null, null, 12, null);
        }
        return z;
    }
}
