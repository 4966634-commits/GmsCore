package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/l5h;", "", "", Constants.EXTRA_UUID, "", "kerningEn", "imgFill", "wfTypeRaw", "Lkotlinx/serialization/json/JsonArray;", "editColors", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILkotlinx/serialization/json/JsonArray;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getUuid", "setUuid", "(Ljava/lang/String;)V", "b", "I", "getKerningEn", "c", "getImgFill", "d", "getWfTypeRaw", "e", "Lkotlinx/serialization/json/JsonArray;", "getEditColors", "()Lkotlinx/serialization/json/JsonArray;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.l5h, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RootConfigInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String uuid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int kerningEn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imgFill;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int wfTypeRaw;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final JsonArray editColors;

    public RootConfigInput() {
        this(null, 0, null, 0, null, 31, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RootConfigInput)) {
            return false;
        }
        RootConfigInput rootConfigInput = (RootConfigInput) other;
        return Intrinsics.areEqual(this.uuid, rootConfigInput.uuid) && this.kerningEn == rootConfigInput.kerningEn && Intrinsics.areEqual(this.imgFill, rootConfigInput.imgFill) && this.wfTypeRaw == rootConfigInput.wfTypeRaw && Intrinsics.areEqual(this.editColors, rootConfigInput.editColors);
    }

    public int hashCode() {
        return (((((((this.uuid.hashCode() * 31) + Integer.hashCode(this.kerningEn)) * 31) + this.imgFill.hashCode()) * 31) + Integer.hashCode(this.wfTypeRaw)) * 31) + this.editColors.hashCode();
    }

    @NotNull
    public String toString() {
        return "RootConfigInput(uuid=" + this.uuid + ", kerningEn=" + this.kerningEn + ", imgFill=" + this.imgFill + ", wfTypeRaw=" + this.wfTypeRaw + ", editColors=" + this.editColors + ")";
    }

    public RootConfigInput(@NotNull String uuid, int i, @NotNull String imgFill, int i2, @NotNull JsonArray editColors) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(imgFill, "imgFill");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        this.uuid = uuid;
        this.kerningEn = i;
        this.imgFill = imgFill;
        this.wfTypeRaw = i2;
        this.editColors = editColors;
    }

    public /* synthetic */ RootConfigInput(String str, int i, String str2, int i2, JsonArray jsonArray, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? "16/4" : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? new JsonArray(CollectionsKt.emptyList()) : jsonArray);
    }
}
