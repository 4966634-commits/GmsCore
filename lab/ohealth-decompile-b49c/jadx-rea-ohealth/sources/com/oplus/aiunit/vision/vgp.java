package com.oplus.aiunit.vision;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bR'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/vgp;", "", "<init>", "()V", "", "time", "", "e", "(J)Ljava/lang/String;", "c", "", "", "b", "Lkotlin/Lazy;", "f", "()Ljava/util/Map;", "weekStrMap", "d", "weekNumStrMap", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class vgp {

    @NotNull
    public static final vgp a = new vgp();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy weekStrMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tgp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return vgp.h();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy weekNumStrMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ugp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return vgp.g();
        }
    });

    @JvmStatic
    @NotNull
    public static final String c(long time) {
        String strJ;
        String string = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault()).toLocalDate().getDayOfWeek().toString();
        Integer num = a.d().get(string);
        return (num == null || (strJ = w0h.j(num.intValue())) == null) ? string : strJ;
    }

    @JvmStatic
    @NotNull
    public static final String e(long time) {
        String strJ;
        String string = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault()).toLocalDate().getDayOfWeek().toString();
        Integer num = a.f().get(string);
        return (num == null || (strJ = w0h.j(num.intValue())) == null) ? string : strJ;
    }

    public static final HashMap g() {
        HashMap map = new HashMap(8, 1.0f);
        map.put("MONDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_monday_num));
        map.put("TUESDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_tuesday_num));
        map.put("WEDNESDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_wednesday_num));
        map.put("THURSDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_thursday_num));
        map.put("FRIDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_friday_num));
        map.put("SATURDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_saturday_num));
        map.put("SUNDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_sunday_num));
        return map;
    }

    public static final HashMap h() {
        HashMap map = new HashMap(8, 1.0f);
        map.put("MONDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_monday));
        map.put("TUESDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_tuesday));
        map.put("WEDNESDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_wednesday));
        map.put("THURSDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_thursday));
        map.put("FRIDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_friday));
        map.put("SATURDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_saturday));
        map.put("SUNDAY", Integer.valueOf(com.heytap.health.base.R$string.lib_base_date_sunday));
        return map;
    }

    public final Map<String, Integer> d() {
        return (Map) weekNumStrMap.getValue();
    }

    public final Map<String, Integer> f() {
        return (Map) weekStrMap.getValue();
    }
}
