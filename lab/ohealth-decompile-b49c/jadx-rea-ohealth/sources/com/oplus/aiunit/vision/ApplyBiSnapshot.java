package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.text.GsonUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018JÜ\u0001\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010\u001dR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b1\u0010\u0018R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010+\u001a\u0004\b2\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b6\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b(\u0010\u0018R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b7\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b0\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b8\u00105R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b.\u0010\u0018R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b*\u0010-¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/xl0;", "", "", "dialType", "groupName", "", "templateId", "isEdit", "", "featureEditor", "timeBean", "timeColor", "imageEditor", "imageEditorSwitch", "photoBean", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "imgCount", "dataMatching", "imgType", "componentsPosition", "components", "<init>", "(IILjava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "c", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILjava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/oplus/aiunit/vision/xl0;", "toString", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", CmcdData.STREAMING_FORMAT_HLS, "b", "j", "Ljava/lang/String;", TtmlNode.TAG_P, "d", CmcdData.STREAMING_FORMAT_SS, "e", "Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "f", "q", "g", "r", "k", "Ljava/lang/Integer;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/Integer;", "o", CmcdData.OBJECT_TYPE_MANIFEST, "n", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xl0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ApplyBiSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int dialType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int groupName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String templateId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int isEdit;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<Integer> featureEditor;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String timeBean;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String timeColor;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<Integer> imageEditor;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer imageEditorSwitch;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String photoBean;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String backgroundColor;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer imgCount;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataMatching;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer imgType;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final String componentsPosition;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<Integer> components;

    public ApplyBiSnapshot(int i, int i2, @Nullable String str, int i3, @Nullable List<Integer> list, @Nullable String str2, @Nullable String str3, @Nullable List<Integer> list2, @Nullable Integer num, @Nullable String str4, @Nullable String str5, @Nullable Integer num2, @Nullable String str6, @Nullable Integer num3, @Nullable String str7, @Nullable List<Integer> list3) {
        this.dialType = i;
        this.groupName = i2;
        this.templateId = str;
        this.isEdit = i3;
        this.featureEditor = list;
        this.timeBean = str2;
        this.timeColor = str3;
        this.imageEditor = list2;
        this.imageEditorSwitch = num;
        this.photoBean = str4;
        this.backgroundColor = str5;
        this.imgCount = num2;
        this.dataMatching = str6;
        this.imgType = num3;
        this.componentsPosition = str7;
        this.components = list3;
    }

    @NotNull
    public final ApplyBiSnapshot a(int dialType, int groupName, @Nullable String templateId, int isEdit, @Nullable List<Integer> featureEditor, @Nullable String timeBean, @Nullable String timeColor, @Nullable List<Integer> imageEditor, @Nullable Integer imageEditorSwitch, @Nullable String photoBean, @Nullable String backgroundColor, @Nullable Integer imgCount, @Nullable String dataMatching, @Nullable Integer imgType, @Nullable String componentsPosition, @Nullable List<Integer> components) {
        return new ApplyBiSnapshot(dialType, groupName, templateId, isEdit, featureEditor, timeBean, timeColor, imageEditor, imageEditorSwitch, photoBean, backgroundColor, imgCount, dataMatching, imgType, componentsPosition, components);
    }

    @NotNull
    public final String c() {
        String strE = GsonUtil.e(MapsKt.linkedMapOf(TuplesKt.to("dialType", Integer.valueOf(this.dialType)), TuplesKt.to("groupName", Integer.valueOf(this.groupName)), TuplesKt.to("templateId", this.templateId), TuplesKt.to("featureEditor", this.featureEditor), TuplesKt.to("timeBean", this.timeBean), TuplesKt.to("timeColor", this.timeColor), TuplesKt.to("imageEditor", this.imageEditor), TuplesKt.to("imageEditorSwitch", this.imageEditorSwitch), TuplesKt.to("photoBean", this.photoBean), TuplesKt.to(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, this.backgroundColor), TuplesKt.to("imgCount", this.imgCount), TuplesKt.to("dataMatching", this.dataMatching), TuplesKt.to("imgType", this.imgType), TuplesKt.to("componentsPosition", this.componentsPosition), TuplesKt.to("components", this.components)));
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        return strE;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final List<Integer> e() {
        return this.components;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyBiSnapshot)) {
            return false;
        }
        ApplyBiSnapshot applyBiSnapshot = (ApplyBiSnapshot) other;
        return this.dialType == applyBiSnapshot.dialType && this.groupName == applyBiSnapshot.groupName && Intrinsics.areEqual(this.templateId, applyBiSnapshot.templateId) && this.isEdit == applyBiSnapshot.isEdit && Intrinsics.areEqual(this.featureEditor, applyBiSnapshot.featureEditor) && Intrinsics.areEqual(this.timeBean, applyBiSnapshot.timeBean) && Intrinsics.areEqual(this.timeColor, applyBiSnapshot.timeColor) && Intrinsics.areEqual(this.imageEditor, applyBiSnapshot.imageEditor) && Intrinsics.areEqual(this.imageEditorSwitch, applyBiSnapshot.imageEditorSwitch) && Intrinsics.areEqual(this.photoBean, applyBiSnapshot.photoBean) && Intrinsics.areEqual(this.backgroundColor, applyBiSnapshot.backgroundColor) && Intrinsics.areEqual(this.imgCount, applyBiSnapshot.imgCount) && Intrinsics.areEqual(this.dataMatching, applyBiSnapshot.dataMatching) && Intrinsics.areEqual(this.imgType, applyBiSnapshot.imgType) && Intrinsics.areEqual(this.componentsPosition, applyBiSnapshot.componentsPosition) && Intrinsics.areEqual(this.components, applyBiSnapshot.components);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getComponentsPosition() {
        return this.componentsPosition;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getDataMatching() {
        return this.dataMatching;
    }

    /* renamed from: h, reason: from getter */
    public final int getDialType() {
        return this.dialType;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.dialType) * 31) + Integer.hashCode(this.groupName)) * 31;
        String str = this.templateId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.isEdit)) * 31;
        List<Integer> list = this.featureEditor;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.timeBean;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.timeColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Integer> list2 = this.imageEditor;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.imageEditorSwitch;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.photoBean;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundColor;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.imgCount;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.dataMatching;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.imgType;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str7 = this.componentsPosition;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<Integer> list3 = this.components;
        return iHashCode13 + (list3 != null ? list3.hashCode() : 0);
    }

    @Nullable
    public final List<Integer> i() {
        return this.featureEditor;
    }

    /* renamed from: j, reason: from getter */
    public final int getGroupName() {
        return this.groupName;
    }

    @Nullable
    public final List<Integer> k() {
        return this.imageEditor;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final Integer getImageEditorSwitch() {
        return this.imageEditorSwitch;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final Integer getImgCount() {
        return this.imgCount;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final Integer getImgType() {
        return this.imgType;
    }

    @Nullable
    /* renamed from: o, reason: from getter */
    public final String getPhotoBean() {
        return this.photoBean;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final String getTimeBean() {
        return this.timeBean;
    }

    @Nullable
    /* renamed from: r, reason: from getter */
    public final String getTimeColor() {
        return this.timeColor;
    }

    /* renamed from: s, reason: from getter */
    public final int getIsEdit() {
        return this.isEdit;
    }

    @NotNull
    public String toString() {
        return "ApplyBiSnapshot(dialType=" + this.dialType + ", groupName=" + this.groupName + ", templateId=" + this.templateId + ", isEdit=" + this.isEdit + ", featureEditor=" + this.featureEditor + ", timeBean=" + this.timeBean + ", timeColor=" + this.timeColor + ", imageEditor=" + this.imageEditor + ", imageEditorSwitch=" + this.imageEditorSwitch + ", photoBean=" + this.photoBean + ", backgroundColor=" + this.backgroundColor + ", imgCount=" + this.imgCount + ", dataMatching=" + this.dataMatching + ", imgType=" + this.imgType + ", componentsPosition=" + this.componentsPosition + ", components=" + this.components + ")";
    }

    public /* synthetic */ ApplyBiSnapshot(int i, int i2, String str, int i3, List list, String str2, String str3, List list2, Integer num, String str4, String str5, Integer num2, String str6, Integer num3, String str7, List list3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 1 : i, (i4 & 2) != 0 ? 1 : i2, (i4 & 4) != 0 ? null : str, i3, (i4 & 16) != 0 ? null : list, (i4 & 32) != 0 ? null : str2, (i4 & 64) != 0 ? null : str3, (i4 & 128) != 0 ? null : list2, (i4 & 256) != 0 ? null : num, (i4 & 512) != 0 ? null : str4, (i4 & 1024) != 0 ? null : str5, (i4 & 2048) != 0 ? null : num2, (i4 & 4096) != 0 ? null : str6, (i4 & 8192) != 0 ? null : num3, (i4 & 16384) != 0 ? null : str7, (i4 & 32768) != 0 ? null : list3);
    }
}
