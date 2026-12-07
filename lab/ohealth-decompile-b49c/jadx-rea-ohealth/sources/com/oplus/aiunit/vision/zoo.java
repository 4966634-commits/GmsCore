package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 82\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\"\u0010!\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\"\u00104\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00107\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\f\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u0010\u0010R\"\u0010:\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\"\u0010<\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010/\u001a\u0004\b;\u00101\"\u0004\b\f\u00103R\"\u0010?\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010/\u001a\u0004\b=\u00101\"\u0004\b>\u00103R(\u0010F\u001a\b\u0012\u0004\u0012\u00020.0@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/oplus/aiunit/vision/zoo;", "Lcom/oplus/aiunit/vision/ysh;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", CmcdData.STREAM_TYPE_LIVE, "I", "v", "()I", "G", "(I)V", "fps", CmcdData.OBJECT_TYPE_MANIFEST, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "L", "jpegQuality", "n", "B", "M", "loop", "o", "t", "setAlignStyle", "alignStyle", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "setAlignObj", "alignObj", "", "q", "Z", "D", "()Z", "setTagClick", "(Z)V", "tagClick", "r", ExifInterface.LONGITUDE_EAST, "setTagWfEnter", "tagWfEnter", "", "Ljava/lang/String;", "w", "()Ljava/lang/String;", "H", "(Ljava/lang/String;)V", "frameFolder", "u", UserInfo.SEX_FEMALE, "boundType", "y", "J", "healthRoot", "x", "healthEndValues", "C", "N", "staticFrame", "", "Ljava/util/List;", "z", "()Ljava/util/List;", "K", "(Ljava/util/List;)V", "healthStaticFrames", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zoo extends ysh {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p, reason: from kotlin metadata */
    public int alignObj;

    /* renamed from: t, reason: from kotlin metadata */
    public int boundType;

    /* renamed from: l, reason: from kotlin metadata */
    public int fps = 30;

    /* renamed from: m, reason: from kotlin metadata */
    public int jpegQuality = 85;

    /* renamed from: n, reason: from kotlin metadata */
    public int loop = 1;

    /* renamed from: o, reason: from kotlin metadata */
    public int alignStyle = 21;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean tagClick = true;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean tagWfEnter = true;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String frameFolder = "";

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public String healthRoot = "";

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String healthEndValues = "";

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public String staticFrame = "";

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public List<String> healthStaticFrames = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001a\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\nR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/zoo$a;", "", "<init>", "()V", "", "fps", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "DEFAULT_ALIGN_STYLE", "I", "DEFAULT_FPS", "DEFAULT_JPEG_QUALITY", "DEFAULT_LOOP", "", "JSON_KEY_ALIGN", "Ljava/lang/String;", "JSON_KEY_ALIGN_OBJ", "JSON_KEY_BOUND_TYPE", "JSON_KEY_FPS", "JSON_KEY_FRAME_FOLDER", "JSON_KEY_HEALTH_END_VALUES", "JSON_KEY_HEALTH_ROOT", "JSON_KEY_HEALTH_STATIC_FRAMES", "JSON_KEY_JPEG_QUALITY", "JSON_KEY_LOOP", "JSON_KEY_STATIC_FRAME", "JSON_KEY_TAG_CLICK", "JSON_KEY_TAG_WF_ENTER", "MAX_FPS", "MIN_FPS", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zoo$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int fps) {
            if (1 > fps || fps >= 31) {
                throw new IllegalArgumentException("VjaAnimation fps 越界：实际=" + fps + "，合法范围 1..30");
            }
        }

        public Companion() {
        }
    }

    /* renamed from: A, reason: from getter */
    public final int getJpegQuality() {
        return this.jpegQuality;
    }

    /* renamed from: B, reason: from getter */
    public final int getLoop() {
        return this.loop;
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final String getStaticFrame() {
        return this.staticFrame;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getTagClick() {
        return this.tagClick;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getTagWfEnter() {
        return this.tagWfEnter;
    }

    public final void F(int i) {
        this.boundType = i;
    }

    public final void G(int i) {
        this.fps = i;
    }

    public final void H(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.frameFolder = str;
    }

    public final void I(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.healthEndValues = str;
    }

    public final void J(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.healthRoot = str;
    }

    public final void K(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.healthStaticFrames = list;
    }

    public final void L(int i) {
        this.jpegQuality = i;
    }

    public final void M(int i) {
        this.loop = i;
    }

    public final void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.staticFrame = str;
    }

    @Override // com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        int iF = eb1.f(json, "fps", 30);
        this.fps = iF;
        INSTANCE.a(iF);
        this.jpegQuality = eb1.f(json, "jpeg_quality", 85);
        this.loop = eb1.f(json, "loop", 1);
        this.alignStyle = eb1.f(json, "align", 21);
        this.alignObj = eb1.f(json, "alian_obj", 0);
        this.tagClick = eb1.b(json, "tag_click", true);
        this.tagWfEnter = eb1.b(json, "tag_wf_enter", true);
        this.frameFolder = eb1.i(json, "frame_folder", "");
        this.boundType = eb1.f(json, "bound_type", 0);
        this.healthRoot = eb1.i(json, "health_root", "");
        this.healthEndValues = eb1.i(json, "health_end_values", "");
        this.staticFrame = eb1.i(json, "static_frame", "");
        this.healthStaticFrames = i09.b(json, "health_static_frames");
    }

    /* renamed from: s, reason: from getter */
    public final int getAlignObj() {
        return this.alignObj;
    }

    /* renamed from: t, reason: from getter */
    public final int getAlignStyle() {
        return this.alignStyle;
    }

    /* renamed from: u, reason: from getter */
    public final int getBoundType() {
        return this.boundType;
    }

    /* renamed from: v, reason: from getter */
    public final int getFps() {
        return this.fps;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getFrameFolder() {
        return this.frameFolder;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final String getHealthEndValues() {
        return this.healthEndValues;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final String getHealthRoot() {
        return this.healthRoot;
    }

    @NotNull
    public final List<String> z() {
        return this.healthStaticFrames;
    }
}
