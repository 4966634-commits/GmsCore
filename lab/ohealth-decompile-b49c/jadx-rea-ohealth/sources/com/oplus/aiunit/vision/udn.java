package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.api.model.style.TimeType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutCanvas;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutSlots;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\f\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJS\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/udn;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ten;", "style", "Lkotlinx/serialization/json/JsonObject;", "digitSrc", "", "colorHex", "", "Lcom/oplus/aiunit/vision/c4a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ten;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/udn$a;", "component", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;", "canvas", "", "digitsX", "digitsY", "digitsW", "digitsH", "b", "(Lcom/oplus/aiunit/vision/udn$a;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;IIIILkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Lcom/oplus/aiunit/vision/c4a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "slot", "targetW", "targetH", "Lcom/oplus/aiunit/vision/udn$b;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;II)Lcom/oplus/aiunit/vision/udn$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeImageStyleSpecBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeImageStyleSpecBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TimeImageStyleSpecBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n1#2:238\n1#2:249\n1#2:262\n1#2:275\n1617#3,9:239\n1869#3:248\n1870#3:250\n1626#3:251\n1617#3,9:252\n1869#3:261\n1870#3:263\n1626#3:264\n1617#3,9:265\n1869#3:274\n1870#3:276\n1626#3:277\n*S KotlinDebug\n*F\n+ 1 TimeImageStyleSpecBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TimeImageStyleSpecBuilder\n*L\n115#1:249\n139#1:262\n161#1:275\n115#1:239,9\n115#1:248\n115#1:250\n115#1:251\n139#1:252,9\n139#1:261\n139#1:263\n139#1:264\n161#1:265,9\n161#1:274\n161#1:276\n161#1:277\n*E\n"})
/* loaded from: classes2.dex */
public final class udn {

    @NotNull
    public static final udn a = new udn();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/udn$b;", "", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "d", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.udn$b, reason: from toString */
    public static final /* data */ class RectI {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int left;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int top;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int right;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int bottom;

        public RectI(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        /* renamed from: a, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* renamed from: b, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* renamed from: c, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* renamed from: d, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RectI)) {
                return false;
            }
            RectI rectI = (RectI) other;
            return this.left == rectI.left && this.top == rectI.top && this.right == rectI.right && this.bottom == rectI.bottom;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.left) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom);
        }

        @NotNull
        public String toString() {
            return "RectI(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<ImageTimeStyleSpec> a(@NotNull TimeStyleChoice style, @NotNull JsonObject digitSrc, @NotNull String colorHex) {
        int iIntValue;
        int iIntValue2;
        PictureLayoutOption pictureLayoutOption;
        int i;
        Intrinsics.checkNotNullParameter(style, "style");
        JsonObject digitSrc2 = digitSrc;
        Intrinsics.checkNotNullParameter(digitSrc2, "digitSrc");
        String colorHex2 = colorHex;
        Intrinsics.checkNotNullParameter(colorHex2, "colorHex");
        PictureLayoutOption pictureLayout = style.getPictureLayout();
        if (pictureLayout != null) {
            if (!pictureLayout.getEnabled()) {
                pictureLayout = null;
            }
            if (pictureLayout != null) {
                TemplateRect rect = style.getRect();
                if (rect == null) {
                    return CollectionsKt.emptyList();
                }
                TemplateRect rect2 = pictureLayout.getRect();
                boolean z = false;
                int x = rect.getX() + (rect2 != null ? rect2.getX() : 0);
                int y = rect.getY() + (rect2 != null ? rect2.getY() : 0);
                if (rect2 != null) {
                    Integer numValueOf = Integer.valueOf(rect2.getW());
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    iIntValue = numValueOf != null ? numValueOf.intValue() : rect.getW();
                }
                if (rect2 != null) {
                    Integer numValueOf2 = Integer.valueOf(rect2.getH());
                    Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                    iIntValue2 = num != null ? num.intValue() : rect.getH();
                }
                if (iIntValue <= 0 || iIntValue2 <= 0) {
                    return CollectionsKt.emptyList();
                }
                PictureLayoutSlots slots = pictureLayout.getSlots();
                boolean zAreEqual = Intrinsics.areEqual(style.getType(), TimeStyleOption.TYPE_HOUR_MINUTE_SECOND);
                TemplateRect colon1 = slots.getColon1();
                if (!zAreEqual && colon1 != null && colon1.getW() > 0 && colon1.getH() > 0) {
                    z = true;
                }
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                if (zAreEqual) {
                    pictureLayoutOption = pictureLayout;
                    i = iIntValue2;
                    listCreateListBuilder.add(new Component(TimeType.TIME, CollectionsKt.listOf((Object[]) new TemplateRect[]{slots.getHourTens(), slots.getHourOnes(), slots.getColon1(), slots.getMinuteTens(), slots.getMinuteOnes(), slots.getColon2(), slots.getSecondTens(), slots.getSecondOnes()}), slots.getHourTens(), slots.getHourOnes(), CollectionsKt.listOf((Object[]) new TemplateRect[]{slots.getHourTens(), slots.getHourOnes(), slots.getColon1(), slots.getMinuteTens(), slots.getMinuteOnes()})));
                } else {
                    pictureLayoutOption = pictureLayout;
                    i = iIntValue2;
                    if (z) {
                        listCreateListBuilder.add(new Component(TimeType.HOUR_MINUTE, CollectionsKt.listOf((Object[]) new TemplateRect[]{slots.getHourTens(), slots.getHourOnes(), slots.getColon1(), slots.getMinuteTens(), slots.getMinuteOnes()}), slots.getHourTens(), slots.getHourOnes(), null, 16, null));
                    } else {
                        int i2 = 16;
                        DefaultConstructorMarker defaultConstructorMarker = null;
                        List list = null;
                        listCreateListBuilder.add(new Component(TimeType.HOUR, CollectionsKt.listOf((Object[]) new TemplateRect[]{slots.getHourTens(), slots.getHourOnes()}), slots.getHourTens(), slots.getHourOnes(), list, i2, defaultConstructorMarker));
                        listCreateListBuilder.add(new Component(TimeType.MINUTE, CollectionsKt.listOf((Object[]) new TemplateRect[]{slots.getMinuteTens(), slots.getMinuteOnes()}), slots.getMinuteTens(), slots.getMinuteOnes(), list, i2, defaultConstructorMarker));
                    }
                }
                List listBuild = CollectionsKt.build(listCreateListBuilder);
                ArrayList arrayList = new ArrayList();
                Iterator it = listBuild.iterator();
                while (it.hasNext()) {
                    int i3 = x;
                    int i4 = y;
                    int i5 = iIntValue;
                    ImageTimeStyleSpec imageTimeStyleSpecB = a.b((Component) it.next(), pictureLayoutOption.getCanvas(), i3, i4, i5, i, digitSrc2, colorHex2);
                    if (imageTimeStyleSpecB != null) {
                        arrayList.add(imageTimeStyleSpecB);
                    }
                    digitSrc2 = digitSrc;
                    colorHex2 = colorHex;
                    y = i4;
                    iIntValue = i5;
                    x = i3;
                }
                return arrayList;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final ImageTimeStyleSpec b(Component component, PictureLayoutCanvas canvas, int digitsX, int digitsY, int digitsW, int digitsH, JsonObject digitSrc, String colorHex) {
        List<TemplateRect> listB = component.b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            RectI rectIC = a.c((TemplateRect) it.next(), canvas, digitsW, digitsH);
            if (rectIC != null) {
                arrayList.add(rectIC);
            }
        }
        AodLayout aodLayout = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int left = ((RectI) it2.next()).getLeft();
        while (it2.hasNext()) {
            int left2 = ((RectI) it2.next()).getLeft();
            if (left > left2) {
                left = left2;
            }
        }
        Iterator it3 = arrayList.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        int top = ((RectI) it3.next()).getTop();
        while (it3.hasNext()) {
            int top2 = ((RectI) it3.next()).getTop();
            if (top > top2) {
                top = top2;
            }
        }
        Iterator it4 = arrayList.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        int right = ((RectI) it4.next()).getRight();
        while (it4.hasNext()) {
            int right2 = ((RectI) it4.next()).getRight();
            if (right < right2) {
                right = right2;
            }
        }
        Iterator it5 = arrayList.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        int bottom = ((RectI) it5.next()).getBottom();
        while (it5.hasNext()) {
            int bottom2 = ((RectI) it5.next()).getBottom();
            if (bottom < bottom2) {
                bottom = bottom2;
            }
        }
        int i = right - left;
        int i2 = bottom - top;
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        RectI rectIC2 = c(component.getSpacingStart(), canvas, digitsW, digitsH);
        RectI rectIC3 = c(component.getSpacingEnd(), canvas, digitsW, digitsH);
        int iCoerceAtLeast = 0;
        if (rectIC2 != null && rectIC3 != null) {
            iCoerceAtLeast = RangesKt.coerceAtLeast(rectIC3.getLeft() - rectIC2.getRight(), 0);
        }
        List<TemplateRect> listA = component.a();
        if (listA != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it6 = listA.iterator();
            while (it6.hasNext()) {
                RectI rectIC4 = a.c((TemplateRect) it6.next(), canvas, digitsW, digitsH);
                if (rectIC4 != null) {
                    arrayList2.add(rectIC4);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it7 = arrayList2.iterator();
                if (!it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                int left3 = ((RectI) it7.next()).getLeft();
                while (it7.hasNext()) {
                    int left4 = ((RectI) it7.next()).getLeft();
                    if (left3 > left4) {
                        left3 = left4;
                    }
                }
                Iterator it8 = arrayList2.iterator();
                if (!it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                int top3 = ((RectI) it8.next()).getTop();
                while (it8.hasNext()) {
                    int top4 = ((RectI) it8.next()).getTop();
                    if (top3 > top4) {
                        top3 = top4;
                    }
                }
                Iterator it9 = arrayList2.iterator();
                if (!it9.hasNext()) {
                    throw new NoSuchElementException();
                }
                int right3 = ((RectI) it9.next()).getRight();
                while (it9.hasNext()) {
                    int right4 = ((RectI) it9.next()).getRight();
                    if (right3 < right4) {
                        right3 = right4;
                    }
                }
                Iterator it10 = arrayList2.iterator();
                if (!it10.hasNext()) {
                    throw new NoSuchElementException();
                }
                int bottom3 = ((RectI) it10.next()).getBottom();
                while (it10.hasNext()) {
                    int bottom4 = ((RectI) it10.next()).getBottom();
                    if (bottom3 < bottom4) {
                        bottom3 = bottom4;
                    }
                }
                int i3 = right3 - left3;
                int i4 = bottom3 - top3;
                if (i3 > 0 && i4 > 0) {
                    aodLayout = new AodLayout(digitsX + left + MathKt.roundToInt((i - i3) / 2.0f), digitsY + top + MathKt.roundToInt((i2 - i4) / 2.0f), i3, i4);
                }
            }
        }
        return new ImageTimeStyleSpec(component.getTimeType(), digitSrc, digitsX + left, digitsY + top, i, i2, colorHex, FontOption.ALIGN_LEFT, Integer.valueOf(iCoerceAtLeast), aodLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RectI c(TemplateRect slot, PictureLayoutCanvas canvas, int targetW, int targetH) {
        RectI rectI;
        if (slot != null && slot.getW() > 0 && slot.getH() > 0) {
            if ((canvas != null ? canvas.getW() : 0) <= 0) {
                canvas = null;
                if (canvas == null) {
                    float w = targetW / canvas.getW();
                    float h = targetH / canvas.getH();
                    rectI = new RectI(MathKt.roundToInt(slot.getX() * w), MathKt.roundToInt(slot.getY() * h), MathKt.roundToInt((slot.getX() + slot.getW()) * w), MathKt.roundToInt((slot.getY() + slot.getH()) * h));
                } else {
                    rectI = new RectI(slot.getX(), slot.getY(), slot.getX() + slot.getW(), slot.getY() + slot.getH());
                }
                if (rectI.getRight() <= rectI.getLeft() && rectI.getBottom() > rectI.getTop()) {
                    return rectI;
                }
            } else {
                if ((canvas != null ? canvas.getH() : 0) <= 0) {
                }
                if (canvas == null) {
                }
                if (rectI.getRight() <= rectI.getLeft()) {
                }
            }
        }
        return null;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001d\u0010 R!\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/udn$a;", "", "Lcom/heytap/facekit/api/model/style/TimeType;", "timeType", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "slotRects", "spacingStart", "spacingEnd", "aodSlotRects", "<init>", "(Lcom/heytap/facekit/api/model/style/TimeType;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/api/model/style/TimeType;", "e", "()Lcom/heytap/facekit/api/model/style/TimeType;", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.udn$a, reason: from toString */
    public static final /* data */ class Component {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TimeType timeType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateRect> slotRects;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateRect spacingStart;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateRect spacingEnd;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<TemplateRect> aodSlotRects;

        public Component(@NotNull TimeType timeType, @NotNull List<TemplateRect> slotRects, @Nullable TemplateRect templateRect, @Nullable TemplateRect templateRect2, @Nullable List<TemplateRect> list) {
            Intrinsics.checkNotNullParameter(timeType, "timeType");
            Intrinsics.checkNotNullParameter(slotRects, "slotRects");
            this.timeType = timeType;
            this.slotRects = slotRects;
            this.spacingStart = templateRect;
            this.spacingEnd = templateRect2;
            this.aodSlotRects = list;
        }

        @Nullable
        public final List<TemplateRect> a() {
            return this.aodSlotRects;
        }

        @NotNull
        public final List<TemplateRect> b() {
            return this.slotRects;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final TemplateRect getSpacingEnd() {
            return this.spacingEnd;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final TemplateRect getSpacingStart() {
            return this.spacingStart;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final TimeType getTimeType() {
            return this.timeType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Component)) {
                return false;
            }
            Component component = (Component) other;
            return this.timeType == component.timeType && Intrinsics.areEqual(this.slotRects, component.slotRects) && Intrinsics.areEqual(this.spacingStart, component.spacingStart) && Intrinsics.areEqual(this.spacingEnd, component.spacingEnd) && Intrinsics.areEqual(this.aodSlotRects, component.aodSlotRects);
        }

        public int hashCode() {
            int iHashCode = ((this.timeType.hashCode() * 31) + this.slotRects.hashCode()) * 31;
            TemplateRect templateRect = this.spacingStart;
            int iHashCode2 = (iHashCode + (templateRect == null ? 0 : templateRect.hashCode())) * 31;
            TemplateRect templateRect2 = this.spacingEnd;
            int iHashCode3 = (iHashCode2 + (templateRect2 == null ? 0 : templateRect2.hashCode())) * 31;
            List<TemplateRect> list = this.aodSlotRects;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Component(timeType=" + this.timeType + ", slotRects=" + this.slotRects + ", spacingStart=" + this.spacingStart + ", spacingEnd=" + this.spacingEnd + ", aodSlotRects=" + this.aodSlotRects + ")";
        }

        public /* synthetic */ Component(TimeType timeType, List list, TemplateRect templateRect, TemplateRect templateRect2, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(timeType, list, templateRect, templateRect2, (i & 16) != 0 ? null : list2);
        }
    }
}
