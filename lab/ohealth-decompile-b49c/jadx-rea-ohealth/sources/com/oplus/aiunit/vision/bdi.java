package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/bdi;", "", "Lcom/oplus/aiunit/vision/yei;", "statusRepository", "<init>", "(Lcom/oplus/aiunit/vision/yei;)V", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "data", "Lcom/oplus/aiunit/vision/lki;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;)Lcom/oplus/aiunit/vision/lki;", "Lcom/oplus/aiunit/vision/yei;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareGoLauncher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGoLauncher.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareGoLauncher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
/* loaded from: classes2.dex */
public final class bdi {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final yei statusRepository;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public final /* synthetic */ ShareCodeDto i;

        public a(ShareCodeDto shareCodeDto) {
            this.i = shareCodeDto;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShareCodeDto apply(ShareStatusResp it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ici.a.b(this.i, it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ ShareCodeDto i;

        public b(ShareCodeDto shareCodeDto) {
            this.i = shareCodeDto;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShareCodeDto apply(ShareStatusResp it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ici.a.b(this.i, it);
        }
    }

    public bdi(@NotNull yei statusRepository) {
        Intrinsics.checkNotNullParameter(statusRepository, "statusRepository");
        this.statusRepository = statusRepository;
    }

    @NotNull
    public final lki<ShareCodeDto> a(@NotNull ShareCodeDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long lValueOf = Long.valueOf(data.getShareId());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            lki lkiVarS = this.statusRepository.a(lValueOf.longValue()).s(new a(data));
            Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
            return lkiVarS;
        }
        String shareCode = data.getShareCode();
        if (shareCode == null || StringsKt.isBlank(shareCode)) {
            lki<ShareCodeDto> lkiVarR = lki.r(data);
            Intrinsics.checkNotNullExpressionValue(lkiVarR, "just(...)");
            return lkiVarR;
        }
        lki lkiVarS2 = this.statusRepository.c(data.getShareCode()).s(new b(data));
        Intrinsics.checkNotNullExpressionValue(lkiVarS2, "map(...)");
        return lkiVarS2;
    }

    public /* synthetic */ bdi(yei yeiVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new yei() : yeiVar);
    }
}
