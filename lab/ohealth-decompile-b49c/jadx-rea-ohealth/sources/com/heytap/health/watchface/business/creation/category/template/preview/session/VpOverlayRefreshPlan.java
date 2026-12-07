package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\u001aBe\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJz\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b&\u0010)R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b$\u0010)R\u0011\u0010+\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\u001dR\u0011\u0010,\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u001d¨\u0006-"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "", "", "timeBackground", "timeDigits", "topOverlays", "sticker", OutlinedTextFieldKt.BorderId, "mask", "slotMedia", "", "", "changedTopOverlayKeys", "changedSlotMediaKeys", "<init>", "(ZZZZZZZLjava/util/Set;Ljava/util/Set;)V", "b", "(ZZZZZZZLjava/util/Set;Ljava/util/Set;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "k", "()Z", CmcdData.STREAM_TYPE_LIVE, "c", CmcdData.OBJECT_TYPE_MANIFEST, "d", "j", "e", "f", CmcdData.STREAMING_FORMAT_HLS, "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/Set;", "()Ljava/util/Set;", "n", "isAll", "affectsNothing", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VpOverlayRefreshPlan {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    @NotNull
    public static final VpOverlayRefreshPlan l = new VpOverlayRefreshPlan(true, true, true, true, true, true, true, null, null, RendererCapabilities.DECODER_SUPPORT_MASK, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean timeBackground;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean timeDigits;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean topOverlays;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean sticker;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean border;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean mask;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean slotMedia;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Set<String> changedTopOverlayKeys;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Set<String> changedSlotMediaKeys;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "ALL", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VpOverlayRefreshPlan a() {
            return VpOverlayRefreshPlan.l;
        }

        public Companion() {
        }
    }

    public VpOverlayRefreshPlan(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, @Nullable Set<String> set, @Nullable Set<String> set2) {
        this.timeBackground = z;
        this.timeDigits = z2;
        this.topOverlays = z3;
        this.sticker = z4;
        this.border = z5;
        this.mask = z6;
        this.slotMedia = z7;
        this.changedTopOverlayKeys = set;
        this.changedSlotMediaKeys = set2;
    }

    public static /* synthetic */ VpOverlayRefreshPlan c(VpOverlayRefreshPlan vpOverlayRefreshPlan, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Set set, Set set2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = vpOverlayRefreshPlan.timeBackground;
        }
        if ((i & 2) != 0) {
            z2 = vpOverlayRefreshPlan.timeDigits;
        }
        if ((i & 4) != 0) {
            z3 = vpOverlayRefreshPlan.topOverlays;
        }
        if ((i & 8) != 0) {
            z4 = vpOverlayRefreshPlan.sticker;
        }
        if ((i & 16) != 0) {
            z5 = vpOverlayRefreshPlan.border;
        }
        if ((i & 32) != 0) {
            z6 = vpOverlayRefreshPlan.mask;
        }
        if ((i & 64) != 0) {
            z7 = vpOverlayRefreshPlan.slotMedia;
        }
        if ((i & 128) != 0) {
            set = vpOverlayRefreshPlan.changedTopOverlayKeys;
        }
        if ((i & 256) != 0) {
            set2 = vpOverlayRefreshPlan.changedSlotMediaKeys;
        }
        Set set3 = set;
        Set set4 = set2;
        boolean z8 = z6;
        boolean z9 = z7;
        boolean z10 = z5;
        boolean z11 = z3;
        return vpOverlayRefreshPlan.b(z, z2, z11, z4, z10, z8, z9, set3, set4);
    }

    @NotNull
    public final VpOverlayRefreshPlan b(boolean timeBackground, boolean timeDigits, boolean topOverlays, boolean sticker, boolean border, boolean mask, boolean slotMedia, @Nullable Set<String> changedTopOverlayKeys, @Nullable Set<String> changedSlotMediaKeys) {
        return new VpOverlayRefreshPlan(timeBackground, timeDigits, topOverlays, sticker, border, mask, slotMedia, changedTopOverlayKeys, changedSlotMediaKeys);
    }

    public final boolean d() {
        return (this.timeBackground || this.timeDigits || this.topOverlays || this.sticker || this.border || this.mask || this.slotMedia) ? false : true;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getBorder() {
        return this.border;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VpOverlayRefreshPlan)) {
            return false;
        }
        VpOverlayRefreshPlan vpOverlayRefreshPlan = (VpOverlayRefreshPlan) other;
        return this.timeBackground == vpOverlayRefreshPlan.timeBackground && this.timeDigits == vpOverlayRefreshPlan.timeDigits && this.topOverlays == vpOverlayRefreshPlan.topOverlays && this.sticker == vpOverlayRefreshPlan.sticker && this.border == vpOverlayRefreshPlan.border && this.mask == vpOverlayRefreshPlan.mask && this.slotMedia == vpOverlayRefreshPlan.slotMedia && Intrinsics.areEqual(this.changedTopOverlayKeys, vpOverlayRefreshPlan.changedTopOverlayKeys) && Intrinsics.areEqual(this.changedSlotMediaKeys, vpOverlayRefreshPlan.changedSlotMediaKeys);
    }

    @Nullable
    public final Set<String> f() {
        return this.changedSlotMediaKeys;
    }

    @Nullable
    public final Set<String> g() {
        return this.changedTopOverlayKeys;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getMask() {
        return this.mask;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Boolean.hashCode(this.timeBackground) * 31) + Boolean.hashCode(this.timeDigits)) * 31) + Boolean.hashCode(this.topOverlays)) * 31) + Boolean.hashCode(this.sticker)) * 31) + Boolean.hashCode(this.border)) * 31) + Boolean.hashCode(this.mask)) * 31) + Boolean.hashCode(this.slotMedia)) * 31;
        Set<String> set = this.changedTopOverlayKeys;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.changedSlotMediaKeys;
        return iHashCode2 + (set2 != null ? set2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSlotMedia() {
        return this.slotMedia;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getSticker() {
        return this.sticker;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getTimeBackground() {
        return this.timeBackground;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getTimeDigits() {
        return this.timeDigits;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getTopOverlays() {
        return this.topOverlays;
    }

    public final boolean n() {
        return this.timeBackground && this.timeDigits && this.topOverlays && this.sticker && this.border && this.mask && this.slotMedia && this.changedTopOverlayKeys == null && this.changedSlotMediaKeys == null;
    }

    @NotNull
    public String toString() {
        return "VpOverlayRefreshPlan(timeBackground=" + this.timeBackground + ", timeDigits=" + this.timeDigits + ", topOverlays=" + this.topOverlays + ", sticker=" + this.sticker + ", border=" + this.border + ", mask=" + this.mask + ", slotMedia=" + this.slotMedia + ", changedTopOverlayKeys=" + this.changedTopOverlayKeys + ", changedSlotMediaKeys=" + this.changedSlotMediaKeys + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ VpOverlayRefreshPlan(boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19, java.util.Set r20, java.util.Set r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 64
            if (r1 == 0) goto L9
            r1 = 0
            r9 = r1
            goto Lb
        L9:
            r9 = r19
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L12
            r10 = r2
            goto L14
        L12:
            r10 = r20
        L14:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L24
            r11 = r2
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r2 = r12
            goto L30
        L24:
            r11 = r21
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
        L30:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.preview.session.VpOverlayRefreshPlan.<init>(boolean, boolean, boolean, boolean, boolean, boolean, boolean, java.util.Set, java.util.Set, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
