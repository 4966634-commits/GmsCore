package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.oplus.aiunit.vision.w0h;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000b\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/ItemListAutoShapeCard;", "Lcom/coui/appcompat/cardlist/COUICardListSelectedItemLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", TtmlNode.TAG_P, "Ljava/lang/reflect/Field;", "R", "Ljava/lang/reflect/Field;", "getDeclaredField", "()Ljava/lang/reflect/Field;", "setDeclaredField", "(Ljava/lang/reflect/Field;)V", "declaredField", "", ExifInterface.LONGITUDE_WEST, "I", "getDp16", "()I", "dp16", "value", "d0", "getMargging", "setMargging", "(I)V", "margging", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardItemLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardItemLayout.kt\ncom/heytap/sporthealth/blib/weiget/ItemListAutoShapeCard\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,276:1\n200#2:277\n*S KotlinDebug\n*F\n+ 1 CardItemLayout.kt\ncom/heytap/sporthealth/blib/weiget/ItemListAutoShapeCard\n*L\n56#1:277\n*E\n"})
/* loaded from: classes10.dex */
public class ItemListAutoShapeCard extends COUICardListSelectedItemLayout {

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public Field declaredField;

    /* renamed from: W, reason: from kotlin metadata */
    public final int dp16;

    /* renamed from: d0, reason: from kotlin metadata */
    public int margging;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ItemListAutoShapeCard(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Field getDeclaredField() {
        return this.declaredField;
    }

    public final int getDp16() {
        return this.dp16;
    }

    public final int getMargging() {
        return this.margging;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        p();
    }

    public void p() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup == null) {
            setPositionInGroup(4);
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        boolean z = iIndexOfChild == viewGroup.getChildCount() - 1;
        boolean z2 = iIndexOfChild == 0;
        if (!z && !z2) {
            setPositionInGroup(2);
            return;
        }
        if (z2 && z) {
            setPositionInGroup(4);
        } else if (z2) {
            setPositionInGroup(1);
        } else if (z) {
            setPositionInGroup(3);
        }
    }

    public final void setDeclaredField(@Nullable Field field) {
        this.declaredField = field;
    }

    public final void setMargging(int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.margging = i;
        Field field = this.declaredField;
        if (field != null) {
            field.set(this, Integer.valueOf(i));
            return;
        }
        Field declaredField = COUICardListSelectedItemLayout.class.getDeclaredField("x");
        declaredField.setAccessible(true);
        declaredField.set(this, Integer.valueOf(i));
        this.declaredField = declaredField;
    }

    public /* synthetic */ ItemListAutoShapeCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemListAutoShapeCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iB = w0h.b(16.0f);
        this.dp16 = iB;
        this.margging = iB;
    }
}
