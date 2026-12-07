package com.oplus.aiunit.vision.slot.scan;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.scan.CodeFormat;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "scanOptions", "", "setValue", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;)I", "", "byteArray", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Lcom/oplus/aiunit/core/protocol/common/ImageFormat;", "format", "([BIILcom/oplus/aiunit/core/protocol/common/ImageFormat;Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;)I", "", "clearTrack", "()V", "Companion", "ScanOptions", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanInputSlot.kt\ncom/oplus/aiunit/vision/slot/scan/ScanInputSlot\n+ 2 ScanInputSlot.kt\ncom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Companion\n*L\n1#1,146:1\n96#2:147\n96#2:148\n96#2:149\n*S KotlinDebug\n*F\n+ 1 ScanInputSlot.kt\ncom/oplus/aiunit/vision/slot/scan/ScanInputSlot\n*L\n34#1:147\n50#1:148\n56#1:149\n*E\n"})
/* loaded from: classes11.dex */
public final class ScanInputSlot extends ym1 {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0002BCBW\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0002\u0010\u0011J\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020\u0000J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\t\u0010;\u001a\u00020\u000fHÆ\u0003Jm\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001J\u0013\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\b\u0010@\u001a\u00020AH\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "", "runType", "", "screenWidth", "screenHeight", "codeFormat", "Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "rect", "Landroid/graphics/Rect;", "isReturnImage", "", "enableTrack", "forceDetect", "point", "Landroid/graphics/Point;", "optimizeTrack", "(IIILcom/oplus/aiunit/vision/result/scan/CodeFormat;Landroid/graphics/Rect;ZZZLandroid/graphics/Point;Z)V", "getCodeFormat", "()Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "setCodeFormat", "(Lcom/oplus/aiunit/vision/result/scan/CodeFormat;)V", "getEnableTrack", "()Z", "setEnableTrack", "(Z)V", "getForceDetect", "setForceDetect", "setReturnImage", "getOptimizeTrack", "setOptimizeTrack", "getPoint", "()Landroid/graphics/Point;", "setPoint", "(Landroid/graphics/Point;)V", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "getRunType", "()I", "setRunType", "(I)V", "getScreenHeight", "setScreenHeight", "getScreenWidth", "setScreenWidth", "applyParam", "Lcom/oplus/aiunit/core/ParamPackage;", "clone", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "Builder", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ScanOptions {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final String PARAM_KEY_CODE_FORMAT = "custom::code_format";

        @NotNull
        private static final String PARAM_KEY_ENABLE_TRACK = "custom::enable_track";

        @NotNull
        private static final String PARAM_KEY_FORCE_DETECT = "custom::force_detect";

        @NotNull
        private static final String PARAM_KEY_POINT_X = "custom::point_x";

        @NotNull
        private static final String PARAM_KEY_POINT_Y = "custom::point_y";

        @NotNull
        private static final String PARAM_KEY_RECT_BOTTOM = "custom::rect_bottom";

        @NotNull
        private static final String PARAM_KEY_RECT_LEFT = "custom::rect_left";

        @NotNull
        private static final String PARAM_KEY_RECT_RIGHT = "custom::rect_right";

        @NotNull
        private static final String PARAM_KEY_RECT_TOP = "custom::rect_top";

        @NotNull
        private static final String PARAM_KEY_RETURN_IMAGE = "custom::is_return_image";

        @NotNull
        private static final String PARAM_KEY_SCAN_RUN_TYPE = "custom::scan_run_type";

        @NotNull
        public static final String PARAM_KEY_SCREEN_HEIGHT = "custom::screen_height";

        @NotNull
        public static final String PARAM_KEY_SCREEN_WIDTH = "custom::screen_width";
        public static final int RUN_TYPE_CLEAR_TRACK = 3;
        public static final int RUN_TYPE_DECODE = 2;
        public static final int RUN_TYPE_DEFAULT = 0;
        public static final int RUN_TYPE_DETECT = 1;

        @NotNull
        private CodeFormat codeFormat;
        private boolean enableTrack;
        private boolean forceDetect;
        private boolean isReturnImage;
        private boolean optimizeTrack;

        @NotNull
        private Point point;

        @NotNull
        private Rect rect;
        private int runType;
        private int screenHeight;
        private int screenWidth;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010/\u001a\u000200R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001a\u0010,\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Builder;", "", "()V", "codeFormat", "Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "getCodeFormat", "()Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "setCodeFormat", "(Lcom/oplus/aiunit/vision/result/scan/CodeFormat;)V", "enableTrack", "", "getEnableTrack", "()Z", "setEnableTrack", "(Z)V", "forceDetect", "getForceDetect", "setForceDetect", "isReturnImage", "setReturnImage", "optimizeTrack", "getOptimizeTrack", "setOptimizeTrack", "point", "Landroid/graphics/Point;", "getPoint", "()Landroid/graphics/Point;", "setPoint", "(Landroid/graphics/Point;)V", "rect", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "runType", "", "getRunType", "()I", "setRunType", "(I)V", "screenHeight", "getScreenHeight", "setScreenHeight", "screenWidth", "getScreenWidth", "setScreenWidth", "build", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Builder {
            private boolean enableTrack;
            private boolean forceDetect;
            private boolean isReturnImage;
            private int runType;
            private int screenHeight;
            private int screenWidth;

            @NotNull
            private CodeFormat codeFormat = CodeFormat.QR_CODE;

            @NotNull
            private Rect rect = new Rect();

            @NotNull
            private Point point = new Point();
            private boolean optimizeTrack = true;

            @NotNull
            public final ScanOptions build() {
                return new ScanOptions(this.runType, this.screenWidth, this.screenHeight, this.codeFormat, this.rect, this.isReturnImage, this.enableTrack, this.forceDetect, this.point, this.optimizeTrack, null);
            }

            @NotNull
            public final CodeFormat getCodeFormat() {
                return this.codeFormat;
            }

            public final boolean getEnableTrack() {
                return this.enableTrack;
            }

            public final boolean getForceDetect() {
                return this.forceDetect;
            }

            public final boolean getOptimizeTrack() {
                return this.optimizeTrack;
            }

            @NotNull
            public final Point getPoint() {
                return this.point;
            }

            @NotNull
            public final Rect getRect() {
                return this.rect;
            }

            public final int getRunType() {
                return this.runType;
            }

            public final int getScreenHeight() {
                return this.screenHeight;
            }

            public final int getScreenWidth() {
                return this.screenWidth;
            }

            /* renamed from: isReturnImage, reason: from getter */
            public final boolean getIsReturnImage() {
                return this.isReturnImage;
            }

            public final void setCodeFormat(@NotNull CodeFormat codeFormat) {
                Intrinsics.checkNotNullParameter(codeFormat, "<set-?>");
                this.codeFormat = codeFormat;
            }

            public final void setEnableTrack(boolean z) {
                this.enableTrack = z;
            }

            public final void setForceDetect(boolean z) {
                this.forceDetect = z;
            }

            public final void setOptimizeTrack(boolean z) {
                this.optimizeTrack = z;
            }

            public final void setPoint(@NotNull Point point) {
                Intrinsics.checkNotNullParameter(point, "<set-?>");
                this.point = point;
            }

            public final void setRect(@NotNull Rect rect) {
                Intrinsics.checkNotNullParameter(rect, "<set-?>");
                this.rect = rect;
            }

            public final void setReturnImage(boolean z) {
                this.isReturnImage = z;
            }

            public final void setRunType(int i) {
                this.runType = i;
            }

            public final void setScreenHeight(int i) {
                this.screenHeight = i;
            }

            public final void setScreenWidth(int i) {
                this.screenWidth = i;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0016\u001a\u00020\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0087\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Companion;", "", "()V", "PARAM_KEY_CODE_FORMAT", "", "PARAM_KEY_ENABLE_TRACK", "PARAM_KEY_FORCE_DETECT", "PARAM_KEY_POINT_X", "PARAM_KEY_POINT_Y", "PARAM_KEY_RECT_BOTTOM", "PARAM_KEY_RECT_LEFT", "PARAM_KEY_RECT_RIGHT", "PARAM_KEY_RECT_TOP", "PARAM_KEY_RETURN_IMAGE", "PARAM_KEY_SCAN_RUN_TYPE", "PARAM_KEY_SCREEN_HEIGHT", "PARAM_KEY_SCREEN_WIDTH", "RUN_TYPE_CLEAR_TRACK", "", "RUN_TYPE_DECODE", "RUN_TYPE_DEFAULT", "RUN_TYPE_DETECT", "build", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @JvmStatic
            @NotNull
            public final ScanOptions build(@NotNull Function1<? super Builder, Unit> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                Builder builder = new Builder();
                block.invoke(builder);
                return builder.build();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ ScanOptions(int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, codeFormat, rect, z, z2, z3, point, z4);
        }

        @JvmStatic
        @NotNull
        public static final ScanOptions build(@NotNull Function1<? super Builder, Unit> function1) {
            return INSTANCE.build(function1);
        }

        public static /* synthetic */ ScanOptions copy$default(ScanOptions scanOptions, int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = scanOptions.runType;
            }
            if ((i4 & 2) != 0) {
                i2 = scanOptions.screenWidth;
            }
            if ((i4 & 4) != 0) {
                i3 = scanOptions.screenHeight;
            }
            if ((i4 & 8) != 0) {
                codeFormat = scanOptions.codeFormat;
            }
            if ((i4 & 16) != 0) {
                rect = scanOptions.rect;
            }
            if ((i4 & 32) != 0) {
                z = scanOptions.isReturnImage;
            }
            if ((i4 & 64) != 0) {
                z2 = scanOptions.enableTrack;
            }
            if ((i4 & 128) != 0) {
                z3 = scanOptions.forceDetect;
            }
            if ((i4 & 256) != 0) {
                point = scanOptions.point;
            }
            if ((i4 & 512) != 0) {
                z4 = scanOptions.optimizeTrack;
            }
            Point point2 = point;
            boolean z5 = z4;
            boolean z6 = z2;
            boolean z7 = z3;
            Rect rect2 = rect;
            boolean z8 = z;
            return scanOptions.copy(i, i2, i3, codeFormat, rect2, z8, z6, z7, point2, z5);
        }

        @NotNull
        public final ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(PARAM_KEY_SCAN_RUN_TYPE, Integer.valueOf(this.runType));
            paramPackage.setParam(PARAM_KEY_SCREEN_WIDTH, Integer.valueOf(this.screenWidth));
            paramPackage.setParam(PARAM_KEY_SCREEN_HEIGHT, Integer.valueOf(this.screenHeight));
            paramPackage.setParam(PARAM_KEY_CODE_FORMAT, Integer.valueOf(this.codeFormat.getFormat()));
            paramPackage.setParam(PARAM_KEY_RECT_LEFT, Integer.valueOf(this.rect.left));
            paramPackage.setParam(PARAM_KEY_RECT_TOP, Integer.valueOf(this.rect.top));
            paramPackage.setParam(PARAM_KEY_RECT_RIGHT, Integer.valueOf(this.rect.right));
            paramPackage.setParam(PARAM_KEY_RECT_BOTTOM, Integer.valueOf(this.rect.bottom));
            paramPackage.setParam(PARAM_KEY_RETURN_IMAGE, Boolean.valueOf(this.isReturnImage));
            paramPackage.setParam(PARAM_KEY_ENABLE_TRACK, Boolean.valueOf(this.enableTrack));
            paramPackage.setParam(PARAM_KEY_FORCE_DETECT, Boolean.valueOf(this.forceDetect));
            paramPackage.setParam(PARAM_KEY_POINT_X, Integer.valueOf(this.point.x));
            paramPackage.setParam(PARAM_KEY_POINT_Y, Integer.valueOf(this.point.y));
            return paramPackage;
        }

        @NotNull
        public final ScanOptions clone() {
            return copy$default(this, 0, 0, 0, null, null, false, false, false, null, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRunType() {
            return this.runType;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getOptimizeTrack() {
            return this.optimizeTrack;
        }

        /* renamed from: component2, reason: from getter */
        public final int getScreenWidth() {
            return this.screenWidth;
        }

        /* renamed from: component3, reason: from getter */
        public final int getScreenHeight() {
            return this.screenHeight;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final CodeFormat getCodeFormat() {
            return this.codeFormat;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final Rect getRect() {
            return this.rect;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getIsReturnImage() {
            return this.isReturnImage;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getEnableTrack() {
            return this.enableTrack;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getForceDetect() {
            return this.forceDetect;
        }

        @NotNull
        /* renamed from: component9, reason: from getter */
        public final Point getPoint() {
            return this.point;
        }

        @NotNull
        public final ScanOptions copy(int runType, int screenWidth, int screenHeight, @NotNull CodeFormat codeFormat, @NotNull Rect rect, boolean isReturnImage, boolean enableTrack, boolean forceDetect, @NotNull Point point, boolean optimizeTrack) {
            Intrinsics.checkNotNullParameter(codeFormat, "codeFormat");
            Intrinsics.checkNotNullParameter(rect, "rect");
            Intrinsics.checkNotNullParameter(point, "point");
            return new ScanOptions(runType, screenWidth, screenHeight, codeFormat, rect, isReturnImage, enableTrack, forceDetect, point, optimizeTrack);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanOptions)) {
                return false;
            }
            ScanOptions scanOptions = (ScanOptions) other;
            return this.runType == scanOptions.runType && this.screenWidth == scanOptions.screenWidth && this.screenHeight == scanOptions.screenHeight && this.codeFormat == scanOptions.codeFormat && Intrinsics.areEqual(this.rect, scanOptions.rect) && this.isReturnImage == scanOptions.isReturnImage && this.enableTrack == scanOptions.enableTrack && this.forceDetect == scanOptions.forceDetect && Intrinsics.areEqual(this.point, scanOptions.point) && this.optimizeTrack == scanOptions.optimizeTrack;
        }

        @NotNull
        public final CodeFormat getCodeFormat() {
            return this.codeFormat;
        }

        public final boolean getEnableTrack() {
            return this.enableTrack;
        }

        public final boolean getForceDetect() {
            return this.forceDetect;
        }

        public final boolean getOptimizeTrack() {
            return this.optimizeTrack;
        }

        @NotNull
        public final Point getPoint() {
            return this.point;
        }

        @NotNull
        public final Rect getRect() {
            return this.rect;
        }

        public final int getRunType() {
            return this.runType;
        }

        public final int getScreenHeight() {
            return this.screenHeight;
        }

        public final int getScreenWidth() {
            return this.screenWidth;
        }

        public int hashCode() {
            return Boolean.hashCode(this.optimizeTrack) + ((this.point.hashCode() + ((Boolean.hashCode(this.forceDetect) + ((Boolean.hashCode(this.enableTrack) + ((Boolean.hashCode(this.isReturnImage) + ((this.rect.hashCode() + ((this.codeFormat.hashCode() + ((Integer.hashCode(this.screenHeight) + ((Integer.hashCode(this.screenWidth) + (Integer.hashCode(this.runType) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public final boolean isReturnImage() {
            return this.isReturnImage;
        }

        public final void setCodeFormat(@NotNull CodeFormat codeFormat) {
            Intrinsics.checkNotNullParameter(codeFormat, "<set-?>");
            this.codeFormat = codeFormat;
        }

        public final void setEnableTrack(boolean z) {
            this.enableTrack = z;
        }

        public final void setForceDetect(boolean z) {
            this.forceDetect = z;
        }

        public final void setOptimizeTrack(boolean z) {
            this.optimizeTrack = z;
        }

        public final void setPoint(@NotNull Point point) {
            Intrinsics.checkNotNullParameter(point, "<set-?>");
            this.point = point;
        }

        public final void setRect(@NotNull Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "<set-?>");
            this.rect = rect;
        }

        public final void setReturnImage(boolean z) {
            this.isReturnImage = z;
        }

        public final void setRunType(int i) {
            this.runType = i;
        }

        public final void setScreenHeight(int i) {
            this.screenHeight = i;
        }

        public final void setScreenWidth(int i) {
            this.screenWidth = i;
        }

        @NotNull
        public String toString() {
            return "DupOptions[runType: " + this.runType + ", screenWidth: " + this.screenWidth + "screenHeight: " + this.screenHeight + "codeFormat: " + this.codeFormat + "rect: " + this.rect + AbstractJsonLexerKt.END_LIST;
        }

        private ScanOptions(int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4) {
            this.runType = i;
            this.screenWidth = i2;
            this.screenHeight = i3;
            this.codeFormat = codeFormat;
            this.rect = rect;
            this.isReturnImage = z;
            this.enableTrack = z2;
            this.forceDetect = z3;
            this.point = point;
            this.optimizeTrack = z4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanInputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    public static /* synthetic */ int setValue$default(ScanInputSlot scanInputSlot, Bitmap bitmap, ScanOptions scanOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            scanOptions = null;
        }
        return scanInputSlot.setValue(bitmap, scanOptions);
    }

    public final void clearTrack() {
        ScanOptions.Companion companion = ScanOptions.INSTANCE;
        ScanOptions.Builder builder = new ScanOptions.Builder();
        builder.setRunType(3);
        getCustomParam().mergeParam(builder.build().applyParam());
    }

    @JvmOverloads
    public final int setValue(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return setValue$default(this, bitmap, null, 2, null);
    }

    public static /* synthetic */ int setValue$default(ScanInputSlot scanInputSlot, byte[] bArr, int i, int i2, ImageFormat imageFormat, ScanOptions scanOptions, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            scanOptions = null;
        }
        return scanInputSlot.setValue(bArr, i, i2, imageFormat, scanOptions);
    }

    @JvmOverloads
    public final int setValue(@NotNull byte[] byteArray, int i, int i2, @NotNull ImageFormat format) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Intrinsics.checkNotNullParameter(format, "format");
        return setValue$default(this, byteArray, i, i2, format, null, 16, null);
    }

    @JvmOverloads
    public final int setValue(@NotNull Bitmap bitmap, @Nullable ScanOptions scanOptions) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (scanOptions == null) {
            ScanOptions.Companion companion = ScanOptions.INSTANCE;
            scanOptions = new ScanOptions.Builder().build();
        }
        getCustomParam().mergeParam(scanOptions.applyParam());
        return setValue(bitmap, false);
    }

    @JvmOverloads
    public final int setValue(@NotNull byte[] byteArray, int width, int height, @NotNull ImageFormat format, @Nullable ScanOptions scanOptions) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Intrinsics.checkNotNullParameter(format, "format");
        if (byteArray.length == 0) {
            return transErrorCode(-1).value();
        }
        if (scanOptions == null) {
            ScanOptions.Companion companion = ScanOptions.INSTANCE;
            scanOptions = new ScanOptions.Builder().build();
        }
        getCustomParam().mergeParam(scanOptions.applyParam());
        return setTargetData(byteArray, width, height, format);
    }
}
