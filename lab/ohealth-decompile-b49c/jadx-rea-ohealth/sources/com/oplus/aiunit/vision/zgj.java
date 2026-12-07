package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\b\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "timeSide", "", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;)Ljava/lang/String;", "", "styleIds", "keyword", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ten;", "style", "Landroid/graphics/RectF;", "f", "(Lcom/oplus/aiunit/vision/ten;)Landroid/graphics/RectF;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSmartLayoutChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutChainKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n295#2,2:256\n295#2,2:258\n*S KotlinDebug\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SmartLayoutChainKt\n*L\n232#1:256,2\n237#1:258,2\n*E\n"})
/* loaded from: classes2.dex */
public final class zgj {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeSide.values().length];
            try {
                iArr[TimeSide.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeSide.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeSide.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeSide.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String d(TimeSide timeSide) {
        int i = a.$EnumSwitchMapping$0[timeSide.ordinal()];
        if (i == 1) {
            return TtmlNode.LEFT;
        }
        if (i == 2) {
            return TtmlNode.RIGHT;
        }
        if (i == 3) {
            return "top";
        }
        if (i == 4) {
            return "bottom";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String e(List<String> list, String str) {
        Object obj;
        Object next;
        List<String> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str2 = (String) next;
            if (StringsKt.equals(str2, str, true)) {
                break;
            }
            if (StringsKt.equals(str2, "time_style_" + str, true)) {
                break;
            }
        }
        String str3 = (String) next;
        if (str3 != null) {
            return str3;
        }
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (StringsKt.contains((CharSequence) next2, (CharSequence) str, true)) {
                obj = next2;
                break;
            }
        }
        return (String) obj;
    }

    public static final RectF f(TimeStyleChoice timeStyleChoice) {
        TemplateRect rect;
        if (timeStyleChoice == null) {
            return null;
        }
        TimeStyleLayoutRects timeStyleLayoutRectsB = l2n.b(timeStyleChoice);
        if (((timeStyleLayoutRectsB == null || (rect = timeStyleLayoutRectsB.getDigits()) == null) && (rect = timeStyleChoice.getRect()) == null) || rect.getW() <= 0 || rect.getH() <= 0) {
            return null;
        }
        return new RectF(rect.getX(), rect.getY(), rect.getX() + rect.getW(), rect.getY() + rect.getH());
    }
}
