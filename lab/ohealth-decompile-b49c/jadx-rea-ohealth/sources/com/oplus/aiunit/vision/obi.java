package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.LocalShareTask;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.business.mine.sharecode.model.ShareCodeStatus;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.oplus.aiunit.vision.aci;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 y2\u00020\u0001:\u0001zB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J!\u0010\u0018\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0003J#\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b%\u0010&J!\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\u001b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020*2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J-\u00105\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\u001b2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u001bH\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020:2\u0006\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010?H\u0014¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010?H\u0014¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010\u0003J\u000f\u0010E\u001a\u00020\fH\u0016¢\u0006\u0004\bE\u0010\u0003J\u0017\u0010G\u001a\u00020\f2\u0006\u0010F\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010K\u001a\u00020\f2\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\tH\u0016¢\u0006\u0004\bK\u0010\u000eJ\u000f\u0010L\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010\u0003R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010h\u001a\u0012\u0012\u0004\u0012\u00020\u001b0dj\b\u0012\u0004\u0012\u00020\u001b`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010k\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010jR\u0016\u0010n\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010^R\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\f0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010j¨\u0006{"}, d2 = {"Lcom/oplus/aiunit/vision/obi;", "Lcom/oplus/aiunit/vision/kbi;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "q0", "(Landroid/content/Intent;)Z", "", "listShareId", "queryShareId", "", "u0", "(JJ)V", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "status", "l0", "(JJLcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;)V", "s0", "t0", "n0", "lastShareId", "append", "o0", "(Ljava/lang/Long;Z)V", "", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "list", "k0", "(Ljava/util/List;)V", "", "lastPageSize", "w0", "(I)Z", "C0", "Lcom/oplus/aiunit/vision/aci;", "m0", "(Ljava/util/List;)Ljava/util/List;", "dto", "Lcom/oplus/aiunit/vision/afi;", "snapshot", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "y0", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Lcom/oplus/aiunit/vision/afi;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "r0", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;)Z", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "stage", "z0", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "localTask", "x0", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Lcom/oplus/aiunit/vision/afi;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;)Ljava/lang/Long;", "v0", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;)J", "time", "", "p0", "(J)Ljava/lang/String;", "k", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", "C", "Q", "P", "shareId", "R", "(J)V", "oldShareId", "newShareId", "S", "K", "Lio/reactivex/rxjava3/disposables/a;", "u", "Lio/reactivex/rxjava3/disposables/a;", "requestDisposable", "Lcom/oplus/aiunit/vision/pbi;", "v", "Lcom/oplus/aiunit/vision/pbi;", "repository", "Lcom/oplus/aiunit/vision/yei;", "w", "Lcom/oplus/aiunit/vision/yei;", "statusRepository", "Lcom/oplus/aiunit/vision/kq3;", "x", "Lcom/oplus/aiunit/vision/kq3;", "itemQueryDisposables", "y", "I", "listGeneration", "Ljava/text/SimpleDateFormat;", "z", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/ArrayList;", "loadedItems", "B", "Z", "hasMore", "isLoadingMore", "D", "autoLoadRounds", "Landroid/os/Handler;", ExifInterface.LONGITUDE_EAST, "Landroid/os/Handler;", "mainHandler", "Lkotlin/Function0;", UserInfo.SEX_FEMALE, "Lkotlin/jvm/functions/Function0;", "taskListener", "G", "deviceContextOptional", "H", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeListPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeListPresenter.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeListPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,441:1\n1#2:442\n2746#3,3:443\n2746#3,3:446\n360#3,7:449\n1563#3:456\n1634#3,3:457\n1208#3,2:460\n1236#3,4:462\n1208#3,2:466\n1236#3,4:468\n1068#3:472\n1869#3,2:473\n*S KotlinDebug\n*F\n+ 1 ShareCodeListPresenter.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeListPresenter\n*L\n121#1:443,3\n129#1:446,3\n161#1:449,7\n269#1:456\n269#1:457,3\n298#1:460,2\n298#1:462,4\n299#1:466,2\n299#1:468,4\n302#1:472\n302#1:473,2\n*E\n"})
/* loaded from: classes2.dex */
public final class obi extends kbi {
    public static final int I = 8;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean hasMore;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isLoadingMore;

    /* renamed from: D, reason: from kotlin metadata */
    public int autoLoadRounds;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean deviceContextOptional;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a requestDisposable;

    /* renamed from: y, reason: from kotlin metadata */
    public int listGeneration;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final pbi repository = new pbi();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final yei statusRepository = new yei();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final kq3 itemQueryDisposables = new kq3();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault());

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<ShareCodeDto> loadedItems = new ArrayList<>();

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> taskListener = new Function0() { // from class: com.oplus.aiunit.vision.mbi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return obi.A0(this.i);
        }
    };

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareTaskStage.values().length];
            try {
                iArr[ShareTaskStage.UPLOAD_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareTaskStage.CREATE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShareTaskStage.UPLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShareTaskStage.CREATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ShareTaskStage.PRESIGNED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ShareTaskStage.REVIEWING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ShareTaskStage.SHARING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ShareTaskStage.PAUSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ShareTaskStage.OFFLINE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ShareTaskStage.EXPIRED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ShareTaskStage.AUDIT_REJECTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 ShareCodeListPresenter.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeListPresenter\n*L\n1#1,328:1\n302#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(obi.this.v0((ShareCodeDto) t2)), Long.valueOf(obi.this.v0((ShareCodeDto) t)));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ boolean j;

        public d(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<ShareCodeDto> pageList) {
            Intrinsics.checkNotNullParameter(pageList, "pageList");
            obi.this.isLoadingMore = false;
            obi.this.k0(pageList);
            if (this.j) {
                obi.this.loadedItems.addAll(pageList);
            } else {
                obi.this.loadedItems.clear();
                obi.this.loadedItems.addAll(pageList);
                lbi lbiVarD0 = obi.d0(obi.this);
                if (lbiVarD0 != null) {
                    lbiVarD0.r7(false);
                }
            }
            obi obiVar = obi.this;
            obiVar.hasMore = obiVar.w0(pageList.size());
            obi.this.C0();
            xbi xbiVar = xbi.a;
            List<ShareCodeDto> listA = xbiVar.a(obi.this.loadedItems);
            if (!listA.isEmpty()) {
                lbi lbiVarD02 = obi.d0(obi.this);
                if (lbiVarD02 != null) {
                    lbiVarD02.a3(obi.this.m0(listA));
                }
                lbi lbiVarD03 = obi.d0(obi.this);
                if (lbiVarD03 != null) {
                    lbiVarD03.S5();
                    return;
                }
                return;
            }
            if (xbiVar.c(true, obi.this.hasMore, obi.this.autoLoadRounds, 5)) {
                obi.this.autoLoadRounds++;
                obi.this.n0();
                return;
            }
            lbi lbiVarD04 = obi.d0(obi.this);
            if (lbiVarD04 != null) {
                lbiVarD04.T6();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ boolean j;

        public e(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            obi.this.isLoadingMore = false;
            obi.this.C0();
            hnp.b("ShareCodeListPresenter", "queryMyShareCodes error: " + throwable.getMessage());
            if (this.j) {
                lbi lbiVarD0 = obi.d0(obi.this);
                if (lbiVarD0 != null) {
                    lbiVarD0.S5();
                    return;
                }
                return;
            }
            lbi lbiVarD02 = obi.d0(obi.this);
            if (lbiVarD02 != null) {
                lbiVarD02.r7(false);
            }
            lbi lbiVarD03 = obi.d0(obi.this);
            if (lbiVarD03 != null) {
                lbiVarD03.w2();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ int i;
        public final /* synthetic */ obi j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;

        public f(int i, obi obiVar, long j, long j2) {
            this.i = i;
            this.j = obiVar;
            this.k = j;
            this.l = j2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareStatusResp status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (this.i != this.j.listGeneration) {
                return;
            }
            this.j.l0(this.k, this.l, status);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public final /* synthetic */ int i;
        public final /* synthetic */ obi j;

        public g(int i, obi obiVar) {
            this.i = i;
            this.j = obiVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareCodeListPresenter", "queryShareStatus error: " + error.getMessage());
            if (this.i != this.j.listGeneration) {
                return;
            }
            this.j.Q();
        }
    }

    public static final Unit A0(final obi obiVar) {
        obiVar.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.nbi
            @Override // java.lang.Runnable
            public final void run() {
                obi.B0(this.i);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void B0(obi obiVar) {
        obiVar.t0();
    }

    public static final /* synthetic */ lbi d0(obi obiVar) {
        return (lbi) obiVar.j();
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(@Nullable Bundle savedInstanceState) {
        TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
        templateShareTaskManager.U();
        templateShareTaskManager.v(this.taskListener);
        Q();
    }

    public final void C0() {
        lbi lbiVar = (lbi) j();
        if (lbiVar != null) {
            lbiVar.h4(this.hasMore, this.isLoadingMore);
        }
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void K() {
        TemplateShareTaskManager.a.r0(this.taskListener);
        this.mainHandler.removeCallbacksAndMessages(null);
        io.reactivex.rxjava3.disposables.a aVar = this.requestDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.requestDisposable = null;
        this.itemQueryDisposables.d();
        super.K();
    }

    @Override // com.oplus.aiunit.vision.kbi
    public void P() {
        if (this.hasMore && !this.isLoadingMore && wrc.e()) {
            n0();
        }
    }

    @Override // com.oplus.aiunit.vision.kbi
    public void Q() {
        this.itemQueryDisposables.d();
        this.listGeneration++;
        this.hasMore = false;
        this.isLoadingMore = false;
        this.autoLoadRounds = 0;
        this.loadedItems.clear();
        C0();
        if (wrc.e()) {
            lbi lbiVar = (lbi) j();
            if (lbiVar != null) {
                lbiVar.r7(true);
            }
            o0(null, false);
            return;
        }
        lbi lbiVar2 = (lbi) j();
        if (lbiVar2 != null) {
            lbiVar2.r7(false);
        }
        lbi lbiVar3 = (lbi) j();
        if (lbiVar3 != null) {
            lbiVar3.b3();
        }
    }

    @Override // com.oplus.aiunit.vision.kbi
    public void R(long shareId) {
        ArrayList<ShareCodeDto> arrayList;
        if (shareId > 0 && ((arrayList = this.loadedItems) == null || !arrayList.isEmpty())) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if (((ShareCodeDto) it.next()).getShareId() == shareId) {
                    u0(shareId, shareId);
                    return;
                }
            }
        }
        Q();
    }

    @Override // com.oplus.aiunit.vision.kbi
    public void S(long oldShareId, long newShareId) {
        ArrayList<ShareCodeDto> arrayList;
        if (oldShareId > 0 && newShareId > 0 && ((arrayList = this.loadedItems) == null || !arrayList.isEmpty())) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if (((ShareCodeDto) it.next()).getShareId() == oldShareId) {
                    u0(oldShareId, newShareId);
                    return;
                }
            }
        }
        Q();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(@NotNull Intent intent) {
        String strD;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (q0(intent)) {
            super.k(intent);
            return;
        }
        this.deviceContextOptional = true;
        rc8 rc8Var = rc8.a;
        Proto.DeviceInfo deviceInfoC = rc8Var.c();
        this.l = deviceInfoC;
        if (deviceInfoC == null || (strD = deviceInfoC.getDeviceMac()) == null) {
            strD = rc8Var.d();
        } else {
            if (strD.length() <= 0) {
                strD = null;
            }
            if (strD == null) {
            }
        }
        this.p = strD;
        hnp.a("ShareCodeListPresenter", "initArguments without device context, mac=" + (strD != null));
    }

    public final void k0(List<ShareCodeDto> list) {
        TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
        List<ShareCodeDto> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ShareCodeDto shareCodeDto : list2) {
            arrayList.add(new ShareStatusResp(Long.valueOf(shareCodeDto.getShareId()), shareCodeDto.getShareCode(), shareCodeDto.getShareStatus(), null, null, shareCodeDto.getExpireTimeMillis(), shareCodeDto.getUpdateTimemillis(), null, null, shareCodeDto.getCoverUrl(), null, null, null, null, null, null, null, null, null, null, false, 2096536, null));
        }
        templateShareTaskManager.z(arrayList);
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.rg1
    public void l(@Nullable Bundle savedInstanceState) {
        if (!this.deviceContextOptional) {
            super.l(savedInstanceState);
            return;
        }
        lbi lbiVar = (lbi) j();
        if (lbiVar != null) {
            lbiVar.z6(savedInstanceState);
        }
        C(savedInstanceState);
    }

    public final void l0(long listShareId, long queryShareId, ShareStatusResp status) {
        Iterator<ShareCodeDto> it = this.loadedItems.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getShareId() == listShareId) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            Q();
            return;
        }
        ici iciVar = ici.a;
        ShareCodeDto shareCodeDto = this.loadedItems.get(i);
        Intrinsics.checkNotNullExpressionValue(shareCodeDto, "get(...)");
        ShareCodeDto shareCodeDtoCopy$default = ShareCodeDto.copy$default(iciVar.b(shareCodeDto, status), queryShareId, null, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 524286, null);
        if (xbi.a.b(shareCodeDtoCopy$default.getShareStatus())) {
            this.loadedItems.set(i, shareCodeDtoCopy$default);
        } else {
            Intrinsics.checkNotNull(this.loadedItems.remove(i));
        }
        s0();
    }

    public final List<aci> m0(List<ShareCodeDto> list) {
        ArrayList arrayList = new ArrayList();
        List<ShareTaskSnapshot> value = TemplateShareTaskManager.a.O().getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(value, 10)), 16));
        for (Object obj : value) {
            linkedHashMap.put(Long.valueOf(((ShareTaskSnapshot) obj).getShareId()), obj);
        }
        List<LocalShareTask> listT = TemplateShareTaskManager.a.T();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listT, 10)), 16));
        for (Object obj2 : listT) {
            linkedHashMap2.put(Long.valueOf(((LocalShareTask) obj2).getShareId()), obj2);
        }
        String str = "";
        for (ShareCodeDto shareCodeDto : CollectionsKt.sortedWith(list, new c())) {
            String strP0 = p0(v0(shareCodeDto));
            if (!Intrinsics.areEqual(strP0, str)) {
                arrayList.add(new aci.DateHeader(strP0));
                str = strP0;
            }
            ShareTaskSnapshot shareTaskSnapshot = (ShareTaskSnapshot) linkedHashMap.get(Long.valueOf(shareCodeDto.getShareId()));
            arrayList.add(new aci.ShareCard(shareCodeDto, y0(shareCodeDto, shareTaskSnapshot), x0(shareCodeDto, shareTaskSnapshot, (LocalShareTask) linkedHashMap2.get(Long.valueOf(shareCodeDto.getShareId())))));
        }
        return arrayList;
    }

    public final void n0() {
        lbi lbiVar;
        ShareCodeDto shareCodeDto = (ShareCodeDto) CollectionsKt.lastOrNull((List) this.loadedItems);
        Long l = null;
        if (shareCodeDto != null) {
            Long lValueOf = Long.valueOf(shareCodeDto.getShareId());
            if (lValueOf.longValue() > 0) {
                l = lValueOf;
            }
        }
        if (l != null) {
            this.isLoadingMore = true;
            C0();
            o0(l, true);
        } else {
            hnp.g("ShareCodeListPresenter", "loadMore aborted: invalid last shareId");
            if (!xbi.a.a(this.loadedItems).isEmpty() || (lbiVar = (lbi) j()) == null) {
                return;
            }
            lbiVar.T6();
        }
    }

    public final void o0(Long lastShareId, boolean append) {
        io.reactivex.rxjava3.disposables.a aVar = this.requestDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.requestDisposable = this.repository.b(lastShareId, 20).y(pz8.b("wf_share_code")).t(oc0.b()).b(new d(append), new e(append));
    }

    public final String p0(long time) {
        if (time <= 0) {
            return "--";
        }
        if (time < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US) {
            time *= 1000;
        }
        String str = this.dateFormat.format(new Date(time));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean q0(Intent intent) {
        if (oea.d(intent, "bundle_device_info") != null) {
            return true;
        }
        String strH = oea.h(intent, "currentMac");
        return (strH == null || strH.length() == 0) ? false : true;
    }

    public final boolean r0(ShareCodeStatus status) {
        return status == ShareCodeStatus.SHARING || status == ShareCodeStatus.PAUSED || status == ShareCodeStatus.OFFLINE || status == ShareCodeStatus.EXPIRED || status == ShareCodeStatus.AUDIT_REJECTED;
    }

    public final void s0() {
        List<ShareCodeDto> listA = xbi.a.a(this.loadedItems);
        if (listA.isEmpty()) {
            lbi lbiVar = (lbi) j();
            if (lbiVar != null) {
                lbiVar.T6();
                return;
            }
            return;
        }
        lbi lbiVar2 = (lbi) j();
        if (lbiVar2 != null) {
            lbiVar2.a3(m0(listA));
        }
        lbi lbiVar3 = (lbi) j();
        if (lbiVar3 != null) {
            lbiVar3.S5();
        }
    }

    public final void t0() {
        if (this.loadedItems.isEmpty()) {
            return;
        }
        s0();
    }

    public final void u0(long listShareId, long queryShareId) {
        int i = this.listGeneration;
        io.reactivex.rxjava3.disposables.a aVarB = this.statusRepository.a(queryShareId).y(pz8.b("wf_share_status")).t(oc0.b()).b(new f(i, this, listShareId, queryShareId), new g(i, this));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        this.itemQueryDisposables.a(aVarB);
    }

    public final long v0(ShareCodeDto dto) {
        Long createTimemillis = dto.getCreateTimemillis();
        if (createTimemillis != null) {
            return createTimemillis.longValue();
        }
        Long expireTimeMillis = dto.getExpireTimeMillis();
        if (expireTimeMillis != null) {
            return expireTimeMillis.longValue();
        }
        return 0L;
    }

    public final boolean w0(int lastPageSize) {
        return lastPageSize > 0 && lastPageSize >= 20;
    }

    public final Long x0(ShareCodeDto dto, ShareTaskSnapshot snapshot, LocalShareTask localTask) {
        Long uploadStartedAt;
        return (snapshot == null || (uploadStartedAt = snapshot.getUploadStartedAt()) == null) ? localTask != null ? Long.valueOf(localTask.getUploadStartedAt()) : dto.getCreateTimemillis() : uploadStartedAt;
    }

    public final ShareCodeStatus y0(ShareCodeDto dto, ShareTaskSnapshot snapshot) {
        ShareCodeStatus shareCodeStatusZ0;
        ShareTaskStage stage = snapshot != null ? snapshot.getStage() : null;
        ShareCodeStatus shareCodeStatusD = zbi.d(dto.getShareStatus(), dto.getExpireTimeMillis());
        Integer wfType = dto.getWfType();
        boolean z = wfType != null && wfType.intValue() == 10 && dto.getShareStatus() == 0 && !zai.a(dto.getShareCode());
        int i = stage == null ? -1 : b.$EnumSwitchMapping$0[stage.ordinal()];
        if (i == 1 || i == 2) {
            if (!r0(shareCodeStatusD) || z) {
                return stage == ShareTaskStage.UPLOAD_FAILED ? ShareCodeStatus.UPLOAD_FAILED : ShareCodeStatus.CREATE_FAILED;
            }
        } else if (i == 3 || i == 4) {
            return ShareCodeStatus.PENDING_REVIEW;
        }
        return z ? (stage == null || (shareCodeStatusZ0 = z0(stage)) == null) ? ShareCodeStatus.PENDING_REVIEW : shareCodeStatusZ0 : r0(shareCodeStatusD) ? shareCodeStatusD : stage != null ? z0(stage) : ybi.d(ybi.a, dto, 0L, 2, null);
    }

    public final ShareCodeStatus z0(ShareTaskStage stage) {
        switch (b.$EnumSwitchMapping$0[stage.ordinal()]) {
            case 1:
                return ShareCodeStatus.UPLOAD_FAILED;
            case 2:
                return ShareCodeStatus.CREATE_FAILED;
            case 3:
            case 4:
            case 5:
            case 6:
                return ShareCodeStatus.PENDING_REVIEW;
            case 7:
                return ShareCodeStatus.SHARING;
            case 8:
                return ShareCodeStatus.PAUSED;
            case 9:
                return ShareCodeStatus.OFFLINE;
            case 10:
                return ShareCodeStatus.EXPIRED;
            case 11:
                return ShareCodeStatus.AUDIT_REJECTED;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
