package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import java.util.List;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0003\u0013\u0014\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupImage;", "imageList", "", "featureList", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "options", "", "setValue", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;)I", "getMaxUriSize", "()I", "getMaxBitmapSize", "Companion", "DupImage", "DupOptions", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDupInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DupInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/DupInputSlot\n+ 2 DupInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,181:1\n144#2:182\n1855#3:183\n1856#3:186\n13344#4,2:184\n*S KotlinDebug\n*F\n+ 1 DupInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/DupInputSlot\n*L\n76#1:182\n89#1:183\n89#1:186\n91#1:184,2\n*E\n"})
/* loaded from: classes11.dex */
public final class DupInputSlot extends i78 {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0002$%B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0000J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\b\u0010\"\u001a\u00020#H\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0010\"\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "", "runType", "", "isAutoRecycle", "", "isAutoCompress", "compressWidth", "compressHeight", "(IZZII)V", "getCompressHeight", "()I", "setCompressHeight", "(I)V", "getCompressWidth", "setCompressWidth", "()Z", "setAutoCompress", "(Z)V", "setAutoRecycle", "getRunType", "setRunType", "applyParam", "Lcom/oplus/aiunit/core/ParamPackage;", "clone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "Builder", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DupOptions {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int DEFAULT_COMPRESS_TARGET_HEIGHT = 640;
        public static final int DEFAULT_COMPRESS_TARGET_WIDTH = 480;
        public static final int DEFAULT_RUN_TYPE = 1;

        @NotNull
        private static final String PARAM_KEY_AUTO_COMPRESS = "custom::near_dup_auto_compress";

        @NotNull
        private static final String PARAM_KEY_AUTO_RECYCLE = "custom::near_dup_auto_recycle";

        @NotNull
        private static final String PARAM_KEY_COMPRESS_HEIGHT = "custom::near_dup_compress_height";

        @NotNull
        private static final String PARAM_KEY_COMPRESS_WIDTH = "custom::near_dup_compress_width";

        @NotNull
        private static final String PARAM_KEY_RUN_TYPE = "custom::near_dup_run_type";
        private int compressHeight;
        private int compressWidth;
        private boolean isAutoCompress;
        private boolean isAutoRecycle;
        private int runType;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Builder;", "", "()V", "compressHeight", "", "getCompressHeight", "()I", "setCompressHeight", "(I)V", "compressWidth", "getCompressWidth", "setCompressWidth", "isAutoCompress", "", "()Z", "setAutoCompress", "(Z)V", "isAutoRecycle", "setAutoRecycle", "runType", "getRunType", "setRunType", "build", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Builder {
            private boolean isAutoRecycle;
            private int runType = 1;
            private boolean isAutoCompress = true;
            private int compressWidth = DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
            private int compressHeight = DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT;

            @NotNull
            public final DupOptions build() {
                return new DupOptions(this.runType, this.isAutoRecycle, this.isAutoCompress, this.compressWidth, this.compressHeight, null);
            }

            public final int getCompressHeight() {
                return this.compressHeight;
            }

            public final int getCompressWidth() {
                return this.compressWidth;
            }

            public final int getRunType() {
                return this.runType;
            }

            /* renamed from: isAutoCompress, reason: from getter */
            public final boolean getIsAutoCompress() {
                return this.isAutoCompress;
            }

            /* renamed from: isAutoRecycle, reason: from getter */
            public final boolean getIsAutoRecycle() {
                return this.isAutoRecycle;
            }

            public final void setAutoCompress(boolean z) {
                this.isAutoCompress = z;
            }

            public final void setAutoRecycle(boolean z) {
                this.isAutoRecycle = z;
            }

            public final void setCompressHeight(int i) {
                this.compressHeight = i;
            }

            public final void setCompressWidth(int i) {
                this.compressWidth = i;
            }

            public final void setRunType(int i) {
                this.runType = i;
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\r\u001a\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Companion;", "", "()V", "DEFAULT_COMPRESS_TARGET_HEIGHT", "", "DEFAULT_COMPRESS_TARGET_WIDTH", "DEFAULT_RUN_TYPE", "PARAM_KEY_AUTO_COMPRESS", "", "PARAM_KEY_AUTO_RECYCLE", "PARAM_KEY_COMPRESS_HEIGHT", "PARAM_KEY_COMPRESS_WIDTH", "PARAM_KEY_RUN_TYPE", "build", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @JvmStatic
            @NotNull
            public final DupOptions build(@NotNull Function1<? super Builder, Unit> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                Builder builder = new Builder();
                block.invoke(builder);
                return builder.build();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ DupOptions(int i, boolean z, boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, z, z2, i2, i3);
        }

        @JvmStatic
        @NotNull
        public static final DupOptions build(@NotNull Function1<? super Builder, Unit> function1) {
            return INSTANCE.build(function1);
        }

        public static /* synthetic */ DupOptions copy$default(DupOptions dupOptions, int i, boolean z, boolean z2, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = dupOptions.runType;
            }
            if ((i4 & 2) != 0) {
                z = dupOptions.isAutoRecycle;
            }
            if ((i4 & 4) != 0) {
                z2 = dupOptions.isAutoCompress;
            }
            if ((i4 & 8) != 0) {
                i2 = dupOptions.compressWidth;
            }
            if ((i4 & 16) != 0) {
                i3 = dupOptions.compressHeight;
            }
            int i5 = i3;
            boolean z3 = z2;
            return dupOptions.copy(i, z, z3, i2, i5);
        }

        @NotNull
        public final ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(PARAM_KEY_RUN_TYPE, Integer.valueOf(this.runType));
            paramPackage.setParam(PARAM_KEY_AUTO_RECYCLE, Boolean.valueOf(this.isAutoRecycle));
            paramPackage.setParam(PARAM_KEY_AUTO_COMPRESS, Boolean.valueOf(this.isAutoCompress));
            paramPackage.setParam(PARAM_KEY_COMPRESS_WIDTH, Integer.valueOf(this.compressWidth));
            paramPackage.setParam(PARAM_KEY_COMPRESS_HEIGHT, Integer.valueOf(this.compressHeight));
            return paramPackage;
        }

        @NotNull
        public final DupOptions clone() {
            return copy$default(this, 0, false, false, 0, 0, 31, null);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRunType() {
            return this.runType;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsAutoRecycle() {
            return this.isAutoRecycle;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsAutoCompress() {
            return this.isAutoCompress;
        }

        /* renamed from: component4, reason: from getter */
        public final int getCompressWidth() {
            return this.compressWidth;
        }

        /* renamed from: component5, reason: from getter */
        public final int getCompressHeight() {
            return this.compressHeight;
        }

        @NotNull
        public final DupOptions copy(int runType, boolean isAutoRecycle, boolean isAutoCompress, int compressWidth, int compressHeight) {
            return new DupOptions(runType, isAutoRecycle, isAutoCompress, compressWidth, compressHeight);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DupOptions)) {
                return false;
            }
            DupOptions dupOptions = (DupOptions) other;
            return this.runType == dupOptions.runType && this.isAutoRecycle == dupOptions.isAutoRecycle && this.isAutoCompress == dupOptions.isAutoCompress && this.compressWidth == dupOptions.compressWidth && this.compressHeight == dupOptions.compressHeight;
        }

        public final int getCompressHeight() {
            return this.compressHeight;
        }

        public final int getCompressWidth() {
            return this.compressWidth;
        }

        public final int getRunType() {
            return this.runType;
        }

        public int hashCode() {
            return Integer.hashCode(this.compressHeight) + ((Integer.hashCode(this.compressWidth) + ((Boolean.hashCode(this.isAutoCompress) + ((Boolean.hashCode(this.isAutoRecycle) + (Integer.hashCode(this.runType) * 31)) * 31)) * 31)) * 31);
        }

        public final boolean isAutoCompress() {
            return this.isAutoCompress;
        }

        public final boolean isAutoRecycle() {
            return this.isAutoRecycle;
        }

        public final void setAutoCompress(boolean z) {
            this.isAutoCompress = z;
        }

        public final void setAutoRecycle(boolean z) {
            this.isAutoRecycle = z;
        }

        public final void setCompressHeight(int i) {
            this.compressHeight = i;
        }

        public final void setCompressWidth(int i) {
            this.compressWidth = i;
        }

        public final void setRunType(int i) {
            this.runType = i;
        }

        @NotNull
        public String toString() {
            return "DupOptions[runType: " + this.runType + ", isAutoRecycle: " + this.isAutoRecycle + "isAutoCompress: " + this.isAutoCompress + "compressWidth: " + this.compressWidth + "compressHeight: " + this.compressHeight + AbstractJsonLexerKt.END_LIST;
        }

        private DupOptions(int i, boolean z, boolean z2, int i2, int i3) {
            this.runType = i;
            this.isAutoRecycle = z;
            this.isAutoCompress = z2;
            this.compressWidth = i2;
            this.compressHeight = i3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DupInputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int setValue$default(DupInputSlot dupInputSlot, List list, List list2, DupOptions dupOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            dupOptions = null;
        }
        return dupInputSlot.setValue(list, list2, dupOptions);
    }

    public final int getMaxBitmapSize() {
        return 5;
    }

    public final int getMaxUriSize() {
        return Integer.MAX_VALUE;
    }

    @JvmOverloads
    public final int setValue(@NotNull List<DupImage> imageList) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        return setValue$default(this, imageList, null, null, 6, null);
    }

    @JvmOverloads
    public final int setValue(@NotNull List<DupImage> imageList, @Nullable List<float[]> list) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        return setValue$default(this, imageList, list, null, 4, null);
    }

    @JvmOverloads
    public final int setValue(@NotNull List<DupImage> imageList, @Nullable List<float[]> featureList, @Nullable DupOptions options) throws JSONException {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        cleanExistFrameUnit();
        if (imageList.isEmpty()) {
            return transErrorCode(-1).value();
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        int i = 0;
        int i2 = 0;
        for (final DupImage dupImage : imageList) {
            int i3 = i + 1;
            if (dupImage.getUri() == null && dupImage.getBitmap() == null && (featureList == null || featureList.isEmpty())) {
                return transErrorCode(-1).value();
            }
            if (dupImage.getUri() != null) {
                if (i < getMaxUriSize()) {
                    jSONArray2.put(dupImage.getUri());
                }
            } else if (dupImage.getBitmap() != null && i < getMaxBitmapSize()) {
                i2++;
                ParamPackage customParam = getCustomParam();
                if (customParam != null) {
                    customParam.setParam("custom::dup_bitmap_" + dupImage.getTag(), new IBitmap.Stub() { // from class: com.oplus.aiunit.vision.slot.picture.DupInputSlot.setValue.1
                        @Override // com.oplus.aiunit.core.data.IBitmap
                        @NotNull
                        public Bitmap getBitmap() {
                            Bitmap bitmap = dupImage.getBitmap();
                            Intrinsics.checkNotNull(bitmap);
                            return bitmap;
                        }
                    });
                }
            }
            jSONArray.put(dupImage.getTag());
            i = i3;
        }
        JSONObject jSONObject = new JSONObject();
        if (options == null) {
            DupOptions.Companion companion = DupOptions.INSTANCE;
            options = new DupOptions.Builder().build();
        }
        jSONObject.put("runType", options.getRunType());
        jSONObject.put("isAutoRecycle", options.isAutoRecycle());
        jSONObject.put("isAutoCompress", options.isAutoCompress());
        jSONObject.put("compressWidth", options.getCompressWidth());
        jSONObject.put("compressHeight", options.getCompressHeight());
        jSONObject.put("tagList", jSONArray);
        if (jSONArray2.length() > 0) {
            jSONObject.put("uriList", jSONArray2);
        }
        if (featureList != null && !featureList.isEmpty()) {
            JSONArray jSONArray3 = new JSONArray();
            for (float[] fArr : featureList) {
                JSONArray jSONArray4 = new JSONArray();
                for (float f : fArr) {
                    jSONArray4.put(f);
                }
                jSONArray3.put(jSONArray4);
            }
            jSONObject.putOpt("featureList", jSONArray3);
        }
        StringBuilder sb = new StringBuilder("setValue. [tag-");
        sb.append(jSONArray.length());
        sb.append(", uri-");
        sb.append(jSONArray2.length());
        sb.append(", bitmap-");
        sb.append(i2);
        sb.append(", feature-");
        sb.append(featureList != null ? Integer.valueOf(featureList.size()) : null);
        sb.append(AbstractJsonLexerKt.END_LIST);
        o1.a("DupInputSlot", sb.toString());
        setJsonSource(jSONObject.toString());
        return transErrorCode(0).value();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupImage;", "", "tag", "", "uri", "bitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "getUri", "setUri", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DupImage {

        @Nullable
        private Bitmap bitmap;

        @NotNull
        private String tag;

        @Nullable
        private String uri;

        public DupImage(@NotNull String tag, @Nullable String str, @Nullable Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
            this.uri = str;
            this.bitmap = bitmap;
        }

        public static /* synthetic */ DupImage copy$default(DupImage dupImage, String str, String str2, Bitmap bitmap, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dupImage.tag;
            }
            if ((i & 2) != 0) {
                str2 = dupImage.uri;
            }
            if ((i & 4) != 0) {
                bitmap = dupImage.bitmap;
            }
            return dupImage.copy(str, str2, bitmap);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        public final DupImage copy(@NotNull String tag, @Nullable String uri, @Nullable Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new DupImage(tag, uri, bitmap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DupImage)) {
                return false;
            }
            DupImage dupImage = (DupImage) other;
            return Intrinsics.areEqual(this.tag, dupImage.tag) && Intrinsics.areEqual(this.uri, dupImage.uri) && Intrinsics.areEqual(this.bitmap, dupImage.bitmap);
        }

        @Nullable
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        public final String getTag() {
            return this.tag;
        }

        @Nullable
        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            int iHashCode = this.tag.hashCode() * 31;
            String str = this.uri;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Bitmap bitmap = this.bitmap;
            return iHashCode2 + (bitmap != null ? bitmap.hashCode() : 0);
        }

        public final void setBitmap(@Nullable Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        public final void setTag(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.tag = str;
        }

        public final void setUri(@Nullable String str) {
            this.uri = str;
        }

        @NotNull
        public String toString() {
            return "DupImage[" + this.tag + Consistents.SPLIT_DOS + this.uri + AbstractJsonLexerKt.END_LIST;
        }

        public /* synthetic */ DupImage(String str, String str2, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bitmap);
        }
    }
}
