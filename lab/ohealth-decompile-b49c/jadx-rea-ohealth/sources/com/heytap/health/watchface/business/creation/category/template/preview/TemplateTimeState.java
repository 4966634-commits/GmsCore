package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0001`BÝ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b/\u0010.J\u0012\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u0010.J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010.J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b3\u0010+J\u0012\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b4\u0010.J\u0012\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b5\u0010.J\u0012\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b6\u0010.J\u0012\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b7\u0010.Jæ\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b:\u0010#J\u0010\u0010;\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b;\u0010\u001bJ\u001a\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b?\u0010@R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010A\u001a\u0004\bB\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010A\u001a\u0004\bC\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bD\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010A\u001a\u0004\bE\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010F\u001a\u0004\bG\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bH\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bJ\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bK\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bM\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010L\u001a\u0004\bN\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010L\u001a\u0004\bO\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bP\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010A\u001a\u0004\bQ\u0010#R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010I\u001a\u0004\bR\u0010+R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010L\u001a\u0004\bS\u0010.R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010L\u001a\u0004\bT\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\bU\u0010.R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010L\u001a\u0004\bV\u0010.R\u0013\u0010X\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bW\u0010#R\u0013\u0010Z\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bY\u0010#R\u0013\u0010\\\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b[\u0010#R\u0013\u0010^\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b]\u0010#¨\u0006a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Landroid/os/Parcelable;", "", "timeStyleId", "fontId", "fontWeightId", "colorHex", "", "colorShade", "finalColorHex", "Landroid/graphics/Bitmap;", "timeBp", "source", "startX", "startY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "styleType", "timeBgBp", "timeBgStartX", "timeBgStartY", "timeBgWidth", "timeBgHeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()F", "component6", "component7", "()Landroid/graphics/Bitmap;", "component8", "component9", "()Ljava/lang/Float;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTimeStyleId", "getFontId", "getFontWeightId", "getColorHex", UserInfo.SEX_FEMALE, "getColorShade", "getFinalColorHex", "Landroid/graphics/Bitmap;", "getTimeBp", "getSource", "Ljava/lang/Float;", "getStartX", "getStartY", "getWidth", "getHeight", "getStyleType", "getTimeBgBp", "getTimeBgStartX", "getTimeBgStartY", "getTimeBgWidth", "getTimeBgHeight", "getFontStyleName", "fontStyleName", "getFontWeightName", "fontWeightName", "getColorBase", "colorBase", "getFinalColor", "finalColor", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateTimeState implements Parcelable {
    public static final float DEFAULT_COLOR_SHADE = 0.5f;

    @Nullable
    private final String colorHex;
    private final float colorShade;

    @Nullable
    private final String finalColorHex;

    @Nullable
    private final String fontId;

    @Nullable
    private final String fontWeightId;

    @Nullable
    private final Float height;

    @Nullable
    private final String source;

    @Nullable
    private final Float startX;

    @Nullable
    private final Float startY;

    @Nullable
    private final String styleType;

    @Nullable
    private final Bitmap timeBgBp;

    @Nullable
    private final Float timeBgHeight;

    @Nullable
    private final Float timeBgStartX;

    @Nullable
    private final Float timeBgStartY;

    @Nullable
    private final Float timeBgWidth;

    @Nullable
    private final Bitmap timeBp;

    @Nullable
    private final String timeStyleId;

    @Nullable
    private final Float width;
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<TemplateTimeState> CREATOR = new b();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<TemplateTimeState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TemplateTimeState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TemplateTimeState(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readString(), (Bitmap) parcel.readParcelable(TemplateTimeState.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readString(), (Bitmap) parcel.readParcelable(TemplateTimeState.class.getClassLoader()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TemplateTimeState[] newArray(int i) {
            return new TemplateTimeState[i];
        }
    }

    public TemplateTimeState() {
        this(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ TemplateTimeState copy$default(TemplateTimeState templateTimeState, String str, String str2, String str3, String str4, float f, String str5, Bitmap bitmap, String str6, Float f2, Float f3, Float f4, Float f5, String str7, Bitmap bitmap2, Float f6, Float f7, Float f8, Float f9, int i, Object obj) {
        Float f10;
        Float f11;
        String str8 = (i & 1) != 0 ? templateTimeState.timeStyleId : str;
        String str9 = (i & 2) != 0 ? templateTimeState.fontId : str2;
        String str10 = (i & 4) != 0 ? templateTimeState.fontWeightId : str3;
        String str11 = (i & 8) != 0 ? templateTimeState.colorHex : str4;
        float f12 = (i & 16) != 0 ? templateTimeState.colorShade : f;
        String str12 = (i & 32) != 0 ? templateTimeState.finalColorHex : str5;
        Bitmap bitmap3 = (i & 64) != 0 ? templateTimeState.timeBp : bitmap;
        String str13 = (i & 128) != 0 ? templateTimeState.source : str6;
        Float f13 = (i & 256) != 0 ? templateTimeState.startX : f2;
        Float f14 = (i & 512) != 0 ? templateTimeState.startY : f3;
        Float f15 = (i & 1024) != 0 ? templateTimeState.width : f4;
        Float f16 = (i & 2048) != 0 ? templateTimeState.height : f5;
        String str14 = (i & 4096) != 0 ? templateTimeState.styleType : str7;
        Bitmap bitmap4 = (i & 8192) != 0 ? templateTimeState.timeBgBp : bitmap2;
        String str15 = str8;
        Float f17 = (i & 16384) != 0 ? templateTimeState.timeBgStartX : f6;
        Float f18 = (i & 32768) != 0 ? templateTimeState.timeBgStartY : f7;
        Float f19 = (i & 65536) != 0 ? templateTimeState.timeBgWidth : f8;
        if ((i & 131072) != 0) {
            f11 = f19;
            f10 = templateTimeState.timeBgHeight;
        } else {
            f10 = f9;
            f11 = f19;
        }
        return templateTimeState.copy(str15, str9, str10, str11, f12, str12, bitmap3, str13, f13, f14, f15, f16, str14, bitmap4, f17, f18, f11, f10);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getTimeStyleId() {
        return this.timeStyleId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Float getStartY() {
        return this.startY;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Float getWidth() {
        return this.width;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Float getHeight() {
        return this.height;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getStyleType() {
        return this.styleType;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Bitmap getTimeBgBp() {
        return this.timeBgBp;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Float getTimeBgStartX() {
        return this.timeBgStartX;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Float getTimeBgStartY() {
        return this.timeBgStartY;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Float getTimeBgWidth() {
        return this.timeBgWidth;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Float getTimeBgHeight() {
        return this.timeBgHeight;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getFontId() {
        return this.fontId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getFontWeightId() {
        return this.fontWeightId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* renamed from: component5, reason: from getter */
    public final float getColorShade() {
        return this.colorShade;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getFinalColorHex() {
        return this.finalColorHex;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Bitmap getTimeBp() {
        return this.timeBp;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Float getStartX() {
        return this.startX;
    }

    @NotNull
    public final TemplateTimeState copy(@Nullable String timeStyleId, @Nullable String fontId, @Nullable String fontWeightId, @Nullable String colorHex, float colorShade, @Nullable String finalColorHex, @Nullable Bitmap timeBp, @Nullable String source, @Nullable Float startX, @Nullable Float startY, @Nullable Float width, @Nullable Float height, @Nullable String styleType, @Nullable Bitmap timeBgBp, @Nullable Float timeBgStartX, @Nullable Float timeBgStartY, @Nullable Float timeBgWidth, @Nullable Float timeBgHeight) {
        return new TemplateTimeState(timeStyleId, fontId, fontWeightId, colorHex, colorShade, finalColorHex, timeBp, source, startX, startY, width, height, styleType, timeBgBp, timeBgStartX, timeBgStartY, timeBgWidth, timeBgHeight);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTimeState)) {
            return false;
        }
        TemplateTimeState templateTimeState = (TemplateTimeState) other;
        return Intrinsics.areEqual(this.timeStyleId, templateTimeState.timeStyleId) && Intrinsics.areEqual(this.fontId, templateTimeState.fontId) && Intrinsics.areEqual(this.fontWeightId, templateTimeState.fontWeightId) && Intrinsics.areEqual(this.colorHex, templateTimeState.colorHex) && Float.compare(this.colorShade, templateTimeState.colorShade) == 0 && Intrinsics.areEqual(this.finalColorHex, templateTimeState.finalColorHex) && Intrinsics.areEqual(this.timeBp, templateTimeState.timeBp) && Intrinsics.areEqual(this.source, templateTimeState.source) && Intrinsics.areEqual((Object) this.startX, (Object) templateTimeState.startX) && Intrinsics.areEqual((Object) this.startY, (Object) templateTimeState.startY) && Intrinsics.areEqual((Object) this.width, (Object) templateTimeState.width) && Intrinsics.areEqual((Object) this.height, (Object) templateTimeState.height) && Intrinsics.areEqual(this.styleType, templateTimeState.styleType) && Intrinsics.areEqual(this.timeBgBp, templateTimeState.timeBgBp) && Intrinsics.areEqual((Object) this.timeBgStartX, (Object) templateTimeState.timeBgStartX) && Intrinsics.areEqual((Object) this.timeBgStartY, (Object) templateTimeState.timeBgStartY) && Intrinsics.areEqual((Object) this.timeBgWidth, (Object) templateTimeState.timeBgWidth) && Intrinsics.areEqual((Object) this.timeBgHeight, (Object) templateTimeState.timeBgHeight);
    }

    @Nullable
    public final String getColorBase() {
        return this.colorHex;
    }

    @Nullable
    public final String getColorHex() {
        return this.colorHex;
    }

    public final float getColorShade() {
        return this.colorShade;
    }

    @Nullable
    public final String getFinalColor() {
        return this.finalColorHex;
    }

    @Nullable
    public final String getFinalColorHex() {
        return this.finalColorHex;
    }

    @Nullable
    public final String getFontId() {
        return this.fontId;
    }

    @Nullable
    public final String getFontStyleName() {
        return this.fontId;
    }

    @Nullable
    public final String getFontWeightId() {
        return this.fontWeightId;
    }

    @Nullable
    public final String getFontWeightName() {
        return this.fontWeightId;
    }

    @Nullable
    public final Float getHeight() {
        return this.height;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    @Nullable
    public final Float getStartX() {
        return this.startX;
    }

    @Nullable
    public final Float getStartY() {
        return this.startY;
    }

    @Nullable
    public final String getStyleType() {
        return this.styleType;
    }

    @Nullable
    public final Bitmap getTimeBgBp() {
        return this.timeBgBp;
    }

    @Nullable
    public final Float getTimeBgHeight() {
        return this.timeBgHeight;
    }

    @Nullable
    public final Float getTimeBgStartX() {
        return this.timeBgStartX;
    }

    @Nullable
    public final Float getTimeBgStartY() {
        return this.timeBgStartY;
    }

    @Nullable
    public final Float getTimeBgWidth() {
        return this.timeBgWidth;
    }

    @Nullable
    public final Bitmap getTimeBp() {
        return this.timeBp;
    }

    @Nullable
    public final String getTimeStyleId() {
        return this.timeStyleId;
    }

    @Nullable
    public final Float getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.timeStyleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fontId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fontWeightId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.colorHex;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Float.hashCode(this.colorShade)) * 31;
        String str5 = this.finalColorHex;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Bitmap bitmap = this.timeBp;
        int iHashCode6 = (iHashCode5 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str6 = this.source;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f = this.startX;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.startY;
        int iHashCode9 = (iHashCode8 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.width;
        int iHashCode10 = (iHashCode9 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.height;
        int iHashCode11 = (iHashCode10 + (f4 == null ? 0 : f4.hashCode())) * 31;
        String str7 = this.styleType;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Bitmap bitmap2 = this.timeBgBp;
        int iHashCode13 = (iHashCode12 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Float f5 = this.timeBgStartX;
        int iHashCode14 = (iHashCode13 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.timeBgStartY;
        int iHashCode15 = (iHashCode14 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.timeBgWidth;
        int iHashCode16 = (iHashCode15 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.timeBgHeight;
        return iHashCode16 + (f8 != null ? f8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateTimeState(timeStyleId=" + this.timeStyleId + ", fontId=" + this.fontId + ", fontWeightId=" + this.fontWeightId + ", colorHex=" + this.colorHex + ", colorShade=" + this.colorShade + ", finalColorHex=" + this.finalColorHex + ", timeBp=" + this.timeBp + ", source=" + this.source + ", startX=" + this.startX + ", startY=" + this.startY + ", width=" + this.width + ", height=" + this.height + ", styleType=" + this.styleType + ", timeBgBp=" + this.timeBgBp + ", timeBgStartX=" + this.timeBgStartX + ", timeBgStartY=" + this.timeBgStartY + ", timeBgWidth=" + this.timeBgWidth + ", timeBgHeight=" + this.timeBgHeight + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.timeStyleId);
        dest.writeString(this.fontId);
        dest.writeString(this.fontWeightId);
        dest.writeString(this.colorHex);
        dest.writeFloat(this.colorShade);
        dest.writeString(this.finalColorHex);
        dest.writeParcelable(this.timeBp, flags);
        dest.writeString(this.source);
        Float f = this.startX;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.startY;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        Float f3 = this.width;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f3.floatValue());
        }
        Float f4 = this.height;
        if (f4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f4.floatValue());
        }
        dest.writeString(this.styleType);
        dest.writeParcelable(this.timeBgBp, flags);
        Float f5 = this.timeBgStartX;
        if (f5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f5.floatValue());
        }
        Float f6 = this.timeBgStartY;
        if (f6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f6.floatValue());
        }
        Float f7 = this.timeBgWidth;
        if (f7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f7.floatValue());
        }
        Float f8 = this.timeBgHeight;
        if (f8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f8.floatValue());
        }
    }

    public TemplateTimeState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, float f, @Nullable String str5, @Nullable Bitmap bitmap, @Nullable String str6, @Nullable Float f2, @Nullable Float f3, @Nullable Float f4, @Nullable Float f5, @Nullable String str7, @Nullable Bitmap bitmap2, @Nullable Float f6, @Nullable Float f7, @Nullable Float f8, @Nullable Float f9) {
        this.timeStyleId = str;
        this.fontId = str2;
        this.fontWeightId = str3;
        this.colorHex = str4;
        this.colorShade = f;
        this.finalColorHex = str5;
        this.timeBp = bitmap;
        this.source = str6;
        this.startX = f2;
        this.startY = f3;
        this.width = f4;
        this.height = f5;
        this.styleType = str7;
        this.timeBgBp = bitmap2;
        this.timeBgStartX = f6;
        this.timeBgStartY = f7;
        this.timeBgWidth = f8;
        this.timeBgHeight = f9;
    }

    public /* synthetic */ TemplateTimeState(String str, String str2, String str3, String str4, float f, String str5, Bitmap bitmap, String str6, Float f2, Float f3, Float f4, Float f5, String str7, Bitmap bitmap2, Float f6, Float f7, Float f8, Float f9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? 0.5f : f, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : bitmap, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : f2, (i & 512) != 0 ? null : f3, (i & 1024) != 0 ? null : f4, (i & 2048) != 0 ? null : f5, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : bitmap2, (i & 16384) != 0 ? null : f6, (i & 32768) != 0 ? null : f7, (i & 65536) != 0 ? null : f8, (i & 131072) != 0 ? null : f9);
    }
}
