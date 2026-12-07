package com.coui.appcompat.animation.blendanimation;

import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public abstract class COUIProperty<T> extends FloatPropertyCompat<T> {
    public static final COUIViewProperty b = new g("translationX");
    public static final COUIViewProperty c = new h("translationY");
    public static final COUIViewProperty d = new i("translationZ");
    public static final COUIViewProperty e = new j("scaleX");
    public static final COUIViewProperty f = new k("scale");
    public static final COUIViewProperty g = new l("scaleY");
    public static final COUIViewProperty h = new m(Key.ROTATION);
    public static final COUIViewProperty i = new n("rotationX");
    public static final COUIViewProperty j = new o("rotationY");
    public static final COUIViewProperty k = new a("x");
    public static final COUIViewProperty l = new b("y");
    public static final COUIViewProperty m = new c("z");
    public static final COUIViewProperty n = new d("alpha");
    public static final COUIViewProperty o = new e("scrollX");
    public static final COUIViewProperty p = new f("scrollY");
    public float a;

    public static abstract class COUIBlurProperty<T> extends COUIProperty<T> {
        public COUIBlurProperty() {
            super("blur");
        }

        public abstract int b(T t);

        public abstract void c(T t, int i);

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(T t) {
            return b(t);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(T t, float f) {
            c(t, (int) f);
        }
    }

    public static abstract class COUIColorProperty<T> extends COUIProperty<T> {
        public COUIColorProperty() {
            super("color");
        }

        public abstract int b(T t);

        public abstract void c(T t, int i);

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(T t) {
            return b(t);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(T t, float f) {
            c(t, (int) f);
        }
    }

    public static abstract class COUIDefaultProperty<T> extends COUIProperty<T> {
        public COUIDefaultProperty() {
            super("default");
        }
    }

    public static abstract class COUIHeightProperty<T> extends COUIProperty<T> {
        public COUIHeightProperty() {
            super(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
        }

        public abstract float b(T t);

        public abstract void c(T t, float f);

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(T t) {
            return b(t);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(T t, float f) {
            c(t, f);
        }
    }

    public static abstract class COUIRadiusProperty<T> extends COUIProperty<T> {
        public COUIRadiusProperty() {
            super("radius");
        }

        public abstract float b(T t);

        public abstract void c(T t, float f);

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(T t) {
            return b(t);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(T t, float f) {
            c(t, f);
        }
    }

    public static abstract class COUIViewProperty extends COUIProperty<View> {
        public /* synthetic */ COUIViewProperty(String str, g gVar) {
            this(str);
        }

        public COUIViewProperty(String str) {
            super(str);
        }
    }

    public static abstract class COUIWidthProperty<T> extends COUIProperty<T> {
        public COUIWidthProperty() {
            super("width");
        }

        public abstract float b(T t);

        public abstract void c(T t, float f);

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(T t) {
            return b(t);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(T t, float f) {
            c(t, f);
        }
    }

    public class a extends COUIViewProperty {
        public a(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setX(f);
        }
    }

    public class b extends COUIViewProperty {
        public b(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setY(f);
        }
    }

    public class c extends COUIViewProperty {
        public c(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getZ();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setZ(f);
        }
    }

    public class d extends COUIViewProperty {
        public d(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getAlpha();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setAlpha(f);
        }
    }

    public class e extends COUIViewProperty {
        public e(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getScrollX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    public class f extends COUIViewProperty {
        public f(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getScrollY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    public class g extends COUIViewProperty {
        public g(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setTranslationX(f);
        }
    }

    public class h extends COUIViewProperty {
        public h(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setTranslationY(f);
        }
    }

    public class i extends COUIViewProperty {
        public i(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getTranslationZ();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setTranslationZ(f);
        }
    }

    public class j extends COUIViewProperty {
        public j(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setScaleX(f);
        }
    }

    public class k extends COUIViewProperty {
        public k(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public class l extends COUIViewProperty {
        public l(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getScaleY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setScaleY(f);
        }
    }

    public class m extends COUIViewProperty {
        public m(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getRotation();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setRotation(f);
        }
    }

    public class n extends COUIViewProperty {
        public n(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getRotationX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setRotationX(f);
        }
    }

    public class o extends COUIViewProperty {
        public o(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(View view) {
            return view.getRotationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(View view, float f) {
            view.setRotationY(f);
        }
    }

    public COUIProperty(String str) {
        super(str);
        this.a = 0.0f;
        this.a = a(str);
    }

    public static float a(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
            case "rotationY":
            case "rotation":
                return 3.2552084E-4f;
            case "translationX":
            case "translationY":
            case "translationZ":
            case "height":
                return 0.5f;
            case "scaleX":
            case "scaleY":
            case "scale":
                return 3.2552084E-4f;
            case "x":
            case "y":
            case "z":
                return 0.5f;
            case "blur":
                return 1.0f;
            case "alpha":
                return 0.00390625f;
            case "color":
                return 1.0f;
            case "width":
                return 0.5f;
            case "scrollX":
            case "scrollY":
                return 1.0f;
            default:
                return 0.001f;
        }
    }
}
