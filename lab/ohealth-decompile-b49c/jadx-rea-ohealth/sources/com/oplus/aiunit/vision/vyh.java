package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/vyh;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/zvh;", "c", "()Lcom/oplus/aiunit/vision/zvh;", "segment", "", "b", "(Lcom/oplus/aiunit/vision/zvh;)V", "Ljava/util/concurrent/atomic/AtomicReference;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/concurrent/atomic/AtomicReference;", "", "I", "getMAX_SIZE", "()I", "MAX_SIZE", "Lcom/oplus/aiunit/vision/zvh;", "LOCK", "d", "HASH_BUCKET_COUNT", "", "e", "[Ljava/util/concurrent/atomic/AtomicReference;", "hashBuckets", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class vyh {

    @NotNull
    public static final vyh a = new vyh();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int MAX_SIZE = 65536;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final zvh LOCK = new zvh(new byte[0], 0, 0, false, false);

    /* renamed from: d, reason: from kotlin metadata */
    public static final int HASH_BUCKET_COUNT;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<zvh>[] hashBuckets;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        HASH_BUCKET_COUNT = iHighestOneBit;
        AtomicReference<zvh>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        hashBuckets = atomicReferenceArr;
    }

    @JvmStatic
    public static final void b(@NotNull zvh segment) {
        AtomicReference<zvh> atomicReferenceA;
        zvh zvhVar;
        zvh andSet;
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String != null || segment.prev != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.shared || (andSet = (atomicReferenceA = a.a()).getAndSet((zvhVar = LOCK))) == zvhVar) {
            return;
        }
        int i = andSet != null ? andSet.limit : 0;
        if (i >= MAX_SIZE) {
            atomicReferenceA.set(andSet);
            return;
        }
        segment.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String = andSet;
        segment.com.heytap.health.band.cities.CityBean.POS java.lang.String = 0;
        segment.limit = i + 8192;
        atomicReferenceA.set(segment);
    }

    @JvmStatic
    @NotNull
    public static final zvh c() {
        AtomicReference<zvh> atomicReferenceA = a.a();
        zvh zvhVar = LOCK;
        zvh andSet = atomicReferenceA.getAndSet(zvhVar);
        if (andSet == zvhVar) {
            return new zvh();
        }
        if (andSet == null) {
            atomicReferenceA.set(null);
            return new zvh();
        }
        atomicReferenceA.set(andSet.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String);
        andSet.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String = null;
        andSet.limit = 0;
        return andSet;
    }

    public final AtomicReference<zvh> a() {
        return hashBuckets[(int) (Thread.currentThread().getId() & (HASH_BUCKET_COUNT - 1))];
    }
}
