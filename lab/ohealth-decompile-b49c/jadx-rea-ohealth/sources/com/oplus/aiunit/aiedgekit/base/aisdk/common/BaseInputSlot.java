package com.oplus.aiunit.aiedgekit.base.aisdk.common;

import android.graphics.Bitmap;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.pd1;
import java.lang.reflect.Field;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseInputSlot.kt\ncom/oplus/aiunit/aiedgekit/base/aisdk/common/BaseInputSlot\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,75:1\n13309#2,2:76\n*S KotlinDebug\n*F\n+ 1 BaseInputSlot.kt\ncom/oplus/aiunit/aiedgekit/base/aisdk/common/BaseInputSlot\n*L\n41#1:76,2\n*E\n"})
/* loaded from: classes2.dex */
public class BaseInputSlot extends i78 {

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInputSlot(@NotNull l1 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Gson c(Lazy<Gson> lazy) {
        return lazy.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void a(@Nullable T t) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        pd1 pd1Var = t instanceof pd1 ? (pd1) t : null;
        if (pd1Var == null) {
            return;
        }
        Bitmap bitmap = pd1Var.getBitmap();
        if (bitmap != null) {
            setTargetBitmap(bitmap, Boolean.TRUE);
            o1.a("BaseInputSlot", "handleExpendInput setTargetBitmap, config = " + bitmap.getConfig());
        }
        b(pd1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(pd1 pd1Var) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String string;
        String json;
        int iIntValue;
        Lazy lazy = LazyKt.lazy(new Function0<Gson>() { // from class: com.oplus.aiunit.aiedgekit.base.aisdk.common.BaseInputSlot$setSubclassParams$gson$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Gson invoke() {
                return new Gson();
            }
        });
        for (Class<?> superclass = pd1Var.getClass(); superclass != null && !Intrinsics.areEqual(superclass, pd1.class); superclass = superclass.getSuperclass()) {
            Field[] declaredFields = superclass.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                if (!field.isSynthetic()) {
                    field.setAccessible(true);
                    Object obj = field.get(pd1Var);
                    if (obj != null) {
                        Intrinsics.checkNotNull(obj);
                        if (!(obj instanceof Bitmap)) {
                            String name = field.getName();
                            if (obj instanceof String) {
                                string = (String) obj;
                            } else {
                                if (obj instanceof Boolean) {
                                    iIntValue = ((Boolean) obj).booleanValue();
                                } else if (obj instanceof Integer) {
                                    iIntValue = ((Number) obj).intValue();
                                } else if ((obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double)) {
                                    string = obj.toString();
                                } else {
                                    if (obj instanceof int[]) {
                                        json = Arrays.toString((int[]) obj);
                                    } else if (obj instanceof long[]) {
                                        json = Arrays.toString((long[]) obj);
                                    } else if (obj instanceof float[]) {
                                        json = Arrays.toString((float[]) obj);
                                    } else if (obj instanceof double[]) {
                                        json = Arrays.toString((double[]) obj);
                                    } else if (obj instanceof byte[]) {
                                        json = Arrays.toString((byte[]) obj);
                                    } else {
                                        json = c(lazy).toJson(obj);
                                        setCustomParam(name, json);
                                        o1.a("BaseInputSlot", "setSubclassParams: " + name + ", type = " + obj.getClass().getSimpleName());
                                    }
                                    Intrinsics.checkNotNullExpressionValue(json, "toString(...)");
                                    setCustomParam(name, json);
                                    o1.a("BaseInputSlot", "setSubclassParams: " + name + ", type = " + obj.getClass().getSimpleName());
                                }
                                setParamInt(name, iIntValue);
                                o1.a("BaseInputSlot", "setSubclassParams: " + name + ", type = " + obj.getClass().getSimpleName());
                            }
                            setParamString(name, string);
                            o1.a("BaseInputSlot", "setSubclassParams: " + name + ", type = " + obj.getClass().getSimpleName());
                        }
                    }
                }
            }
        }
    }
}
