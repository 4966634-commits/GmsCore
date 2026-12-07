package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ssl;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonArray;", "elementsArray", "", "layer", "", "b", "(Lkotlinx/serialization/json/JsonArray;I)V", "", "Lcom/oplus/aiunit/vision/ysh;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "elements", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ssl {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<ysh> elements = new ArrayList();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ssl$a;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "widgetType", "Lcom/oplus/aiunit/vision/ysh;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/converter/type/ManifestWidgetType;)Lcom/oplus/aiunit/vision/ysh;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ssl$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.ssl$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0559a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ManifestWidgetType.values().length];
                try {
                    iArr[ManifestWidgetType.IMAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ManifestWidgetType.ROTATION_IMAGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ManifestWidgetType.NUMBER_IMAGE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ManifestWidgetType.LINE_IMAGE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ManifestWidgetType.ARC_IMAGE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ManifestWidgetType.TEXT.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ManifestWidgetType.ARC_TEXT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ManifestWidgetType.IMAGE_TEXT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ManifestWidgetType.LINE_PROGRESS.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ManifestWidgetType.ARC_PROGRESS.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ManifestWidgetType.SEQUENCE_FRAME.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[ManifestWidgetType.CLICK_ELEMENT.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[ManifestWidgetType.CLICK_IMAGE.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[ManifestWidgetType.COMPLICATION.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[ManifestWidgetType.MASH_COVER.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[ManifestWidgetType.DATA_LINKAGE_IMAGE.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[ManifestWidgetType.DATA_LINKAGE_SEQUENCE_FRAME.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[ManifestWidgetType.TIME_TEMPLATE.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[ManifestWidgetType.CLOCK.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[ManifestWidgetType.EDIT_WIDGET.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[ManifestWidgetType.FS_ANIMATION.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[ManifestWidgetType.VJA_ANIMATION.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[ManifestWidgetType.STYLE_ANIM.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[ManifestWidgetType.PNG_DELTA_ANIMATION.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ysh a(@NotNull ManifestWidgetType widgetType) {
            Intrinsics.checkNotNullParameter(widgetType, "widgetType");
            switch (C0559a.$EnumSwitchMapping$0[widgetType.ordinal()]) {
                case 1:
                    return new a1a();
                case 2:
                    return new y5h();
                case 3:
                    return new ikc();
                case 4:
                    return new rua();
                case 5:
                    return new hm0();
                case 6:
                    return new r6n();
                case 7:
                    return new lm0();
                case 8:
                    return new a4a();
                case 9:
                    return new tua();
                case 10:
                    return new jm0();
                case 11:
                    return new y1i();
                case 12:
                    return new m83();
                case 13:
                    return new o83();
                case 14:
                    return new hl3();
                case 15:
                    return new r9b();
                case 16:
                    return new iy4();
                case 17:
                    return new ky4();
                case 18:
                    return new wfn();
                case 19:
                    return new ea3();
                case 20:
                    return new xs6();
                case 21:
                    return new r88();
                case 22:
                    return new zoo();
                case 23:
                    return new ra3();
                case 24:
                    return new jqe();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public Companion() {
        }
    }

    @NotNull
    public final List<ysh> a() {
        return this.elements;
    }

    public final void b(@NotNull JsonArray elementsArray, int layer) {
        Intrinsics.checkNotNullParameter(elementsArray, "elementsArray");
        Iterator<JsonElement> it = elementsArray.iterator();
        while (it.hasNext()) {
            JsonObject jsonObject = JsonElementKt.getJsonObject(it.next());
            String strI = eb1.i(jsonObject, "widget", "");
            ManifestWidgetType manifestWidgetTypeA = ManifestWidgetType.INSTANCE.a(strI);
            if (manifestWidgetTypeA == null) {
                throw new SerializationException("unknown widget type: \"" + strI + "\" at layer=" + layer);
            }
            ysh yshVarA = INSTANCE.a(manifestWidgetTypeA);
            yshVarA.k(jsonObject, layer);
            this.elements.add(yshVarA);
        }
    }
}
