package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.facekit.converter.type.AttributeTable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\u000b\u0018\u0000 M2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\"\u0010\"\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010-\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00108\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\"\u0010;\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010%\u001a\u0004\b9\u0010'\"\u0004\b:\u0010)R\"\u0010>\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0012\u001a\u0004\b<\u0010\u0014\"\u0004\b=\u0010\u0016R\"\u0010A\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00100\u001a\u0004\b?\u00102\"\u0004\b@\u00104R\"\u0010D\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00100\u001a\u0004\bB\u00102\"\u0004\bC\u00104R\"\u0010G\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00100\u001a\u0004\bE\u00102\"\u0004\bF\u00104R\"\u0010J\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\bH\u00102\"\u0004\bI\u00104R(\u0010Q\u001a\b\u0012\u0004\u0012\u00020.0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010T\u001a\b\u0012\u0004\u0012\u00020.0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010L\u001a\u0004\bR\u0010N\"\u0004\bS\u0010P¨\u0006V"}, d2 = {"Lcom/oplus/aiunit/vision/r88;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "o", "I", "D", "()I", "R", "(I)V", "fps", TtmlNode.TAG_P, ExifInterface.LONGITUDE_WEST, "loop", "q", "w", "setAlignStyle", "alignStyle", "r", "v", "setAlignObj", "alignObj", "", CmcdData.STREAMING_FORMAT_SS, "Z", "J", "()Z", "setTagClick", "(Z)V", "tagClick", "K", "setTagWfEnter", "tagWfEnter", "", "u", "Ljava/lang/String;", "z", "()Ljava/lang/String;", "N", "(Ljava/lang/String;)V", "compositeFolder", "B", "P", "fgFolder", "x", "L", "autoSplit", "y", "M", "boundType", "H", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "healthRoot", UserInfo.SEX_FEMALE, ExifInterface.GPS_DIRECTION_TRUE, "healthEndValues", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, UserInfo.SEX_OTHER, "compositeStaticFrame", "C", "Q", "fgStaticFrame", "", "Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "()Ljava/util/List;", "S", "(Ljava/util/List;)V", "healthCompositeStaticFrames", "G", "U", "healthFgStaticFrames", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class r88 extends xx4 {

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p, reason: from kotlin metadata */
    public int loop;

    /* renamed from: r, reason: from kotlin metadata */
    public int alignObj;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean autoSplit;

    /* renamed from: x, reason: from kotlin metadata */
    public int boundType;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    /* renamed from: o, reason: from kotlin metadata */
    public int fps = 28;

    /* renamed from: q, reason: from kotlin metadata */
    public int alignStyle = 21;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean tagClick = true;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean tagWfEnter = true;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public String compositeFolder = "";

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String fgFolder = "";

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public String healthRoot = "";

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public String healthEndValues = "";

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public String compositeStaticFrame = "";

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public String fgStaticFrame = "";

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public List<String> healthCompositeStaticFrames = CollectionsKt.emptyList();

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public List<String> healthFgStaticFrames = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR\u0014\u0010\u001d\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\nR\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\n¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/r88$a;", "", "<init>", "()V", "", "fps", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "DEFAULT_ALIGN_STYLE", "I", "DEFAULT_FPS", "DEFAULT_LOOP", "", "JSON_KEY_ALIGN", "Ljava/lang/String;", "JSON_KEY_ALIGN_OBJ", "JSON_KEY_AUTO_SPLIT", "JSON_KEY_BOUND_TYPE", "JSON_KEY_COMPOSITE_FOLDER", "JSON_KEY_COMPOSITE_STATIC_FRAME", "JSON_KEY_FG_FOLDER", "JSON_KEY_FG_STATIC_FRAME", "JSON_KEY_FPS", "JSON_KEY_HEALTH_COMPOSITE_STATIC_FRAMES", "JSON_KEY_HEALTH_END_VALUES", "JSON_KEY_HEALTH_FG_STATIC_FRAMES", "JSON_KEY_HEALTH_ROOT", "JSON_KEY_LOOP", "JSON_KEY_TAG_CLICK", "JSON_KEY_TAG_WF_ENTER", "MAX_FPS", "MIN_FPS", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.r88$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int fps) {
            if (1 > fps || fps >= 31) {
                throw new IllegalArgumentException("FsAnimation fps 越界：实际=" + fps + "，合法范围 1..30");
            }
        }

        public Companion() {
        }
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final String getCompositeStaticFrame() {
        return this.compositeStaticFrame;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final String getFgFolder() {
        return this.fgFolder;
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final String getFgStaticFrame() {
        return this.fgStaticFrame;
    }

    /* renamed from: D, reason: from getter */
    public final int getFps() {
        return this.fps;
    }

    @NotNull
    public final List<String> E() {
        return this.healthCompositeStaticFrames;
    }

    @NotNull
    /* renamed from: F, reason: from getter */
    public final String getHealthEndValues() {
        return this.healthEndValues;
    }

    @NotNull
    public final List<String> G() {
        return this.healthFgStaticFrames;
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public final String getHealthRoot() {
        return this.healthRoot;
    }

    /* renamed from: I, reason: from getter */
    public final int getLoop() {
        return this.loop;
    }

    /* renamed from: J, reason: from getter */
    public final boolean getTagClick() {
        return this.tagClick;
    }

    /* renamed from: K, reason: from getter */
    public final boolean getTagWfEnter() {
        return this.tagWfEnter;
    }

    public final void L(boolean z) {
        this.autoSplit = z;
    }

    public final void M(int i) {
        this.boundType = i;
    }

    public final void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.compositeFolder = str;
    }

    public final void O(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.compositeStaticFrame = str;
    }

    public final void P(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fgFolder = str;
    }

    public final void Q(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fgStaticFrame = str;
    }

    public final void R(int i) {
        this.fps = i;
    }

    public final void S(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.healthCompositeStaticFrames = list;
    }

    public final void T(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.healthEndValues = str;
    }

    public final void U(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.healthFgStaticFrames = list;
    }

    public final void V(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.healthRoot = str;
    }

    public final void W(int i) {
        this.loop = i;
    }

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        int iF = eb1.f(json, "fps", 28);
        this.fps = iF;
        INSTANCE.a(iF);
        this.loop = eb1.f(json, "loop", 0);
        this.alignStyle = eb1.f(json, "align", 21);
        this.alignObj = eb1.f(json, "alian_obj", 0);
        this.tagClick = eb1.b(json, "tag_click", true);
        this.tagWfEnter = eb1.b(json, "tag_wf_enter", true);
        this.compositeFolder = eb1.i(json, "composite_folder", "");
        this.fgFolder = eb1.i(json, "fg_folder", "");
        this.autoSplit = eb1.b(json, "auto_split", false);
        this.boundType = eb1.f(json, "bound_type", 0);
        this.healthRoot = eb1.i(json, "health_root", "");
        this.healthEndValues = eb1.i(json, "health_end_values", "");
        this.compositeStaticFrame = eb1.i(json, "composite_static_frame", "");
        this.fgStaticFrame = eb1.i(json, "fg_static_frame", "");
        this.healthCompositeStaticFrames = i09.b(json, "health_composite_static_frames");
        this.healthFgStaticFrames = i09.b(json, "health_fg_static_frames");
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    /* renamed from: v, reason: from getter */
    public final int getAlignObj() {
        return this.alignObj;
    }

    /* renamed from: w, reason: from getter */
    public final int getAlignStyle() {
        return this.alignStyle;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getAutoSplit() {
        return this.autoSplit;
    }

    /* renamed from: y, reason: from getter */
    public final int getBoundType() {
        return this.boundType;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final String getCompositeFolder() {
        return this.compositeFolder;
    }
}
