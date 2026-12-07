package com.google.android.libraries.wear.protogen;

import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.f98;

/* loaded from: classes4.dex */
public final class b<T> extends SharedSetting<T> {
    public final String a;
    public final String b;
    public final Class c;
    public final ImmutableList d;
    public final ImmutableList e;
    public final Object f;
    public final f98 g;
    public final SettingSpec.FromBytesConverter h;

    public /* synthetic */ b(String str, String str2, Class cls, ImmutableList immutableList, ImmutableList immutableList2, Object obj, f98 f98Var, SettingSpec.FromBytesConverter fromBytesConverter, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = cls;
        this.d = immutableList;
        this.e = immutableList2;
        this.f = obj;
        this.g = f98Var;
        this.h = fromBytesConverter;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        f98 f98Var;
        SettingSpec.FromBytesConverter fromBytesConverter;
        if (obj == this) {
            return true;
        }
        if (obj instanceof SharedSetting) {
            SharedSetting sharedSetting = (SharedSetting) obj;
            if (this.a.equals(sharedSetting.getName()) && this.b.equals(sharedSetting.getFeatureName()) && this.c.equals(sharedSetting.getPayloadType()) && this.d.equals(sharedSetting.getReaders()) && this.e.equals(sharedSetting.getWriters()) && ((obj2 = this.f) != null ? obj2.equals(sharedSetting.getFallbackValue()) : sharedSetting.getFallbackValue() == null) && ((f98Var = this.g) != null ? f98Var.equals(sharedSetting.getToBytesConverter()) : sharedSetting.getToBytesConverter() == null) && ((fromBytesConverter = this.h) != null ? fromBytesConverter.equals(sharedSetting.getFromBytesConverter()) : sharedSetting.getFromBytesConverter() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final T getFallbackValue() {
        return (T) this.f;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final String getFeatureName() {
        return this.b;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final SettingSpec.FromBytesConverter<T> getFromBytesConverter() {
        return this.h;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final String getName() {
        return this.a;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final Class<T> getPayloadType() {
        return this.c;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final ImmutableList<App> getReaders() {
        return this.d;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final f98<T, byte[]> getToBytesConverter() {
        return this.g;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec
    public final ImmutableList<App> getWriters() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        Object obj = this.f;
        int iHashCode2 = ((iHashCode * 1000003) ^ (obj == null ? 0 : obj.hashCode())) * 1000003;
        f98 f98Var = this.g;
        int iHashCode3 = (iHashCode2 ^ (f98Var == null ? 0 : f98Var.hashCode())) * 1000003;
        SettingSpec.FromBytesConverter fromBytesConverter = this.h;
        return iHashCode3 ^ (fromBytesConverter != null ? fromBytesConverter.hashCode() : 0);
    }

    public final String toString() {
        String string = this.c.toString();
        int length = string.length();
        String string2 = this.d.toString();
        int length2 = string2.length();
        String string3 = this.e.toString();
        int length3 = string3.length();
        SettingSpec.FromBytesConverter fromBytesConverter = this.h;
        f98 f98Var = this.g;
        String strValueOf = String.valueOf(this.f);
        String strValueOf2 = String.valueOf(f98Var);
        String strValueOf3 = String.valueOf(fromBytesConverter);
        int length4 = strValueOf.length();
        int length5 = strValueOf2.length();
        int length6 = strValueOf3.length();
        String str = this.a;
        int length7 = str.length();
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(length7 + 33 + str2.length() + 14 + length + 10 + length2 + 10 + length3 + 16 + length4 + 19 + length5 + 21 + length6 + 1);
        sb.append("SharedSetting{name=");
        sb.append(str);
        sb.append(", featureName=");
        sb.append(str2);
        sb.append(", payloadType=");
        sb.append(string);
        sb.append(", readers=");
        sb.append(string2);
        sb.append(", writers=");
        sb.append(string3);
        sb.append(", fallbackValue=");
        sb.append(strValueOf);
        sb.append(", toBytesConverter=");
        sb.append(strValueOf2);
        sb.append(", fromBytesConverter=");
        sb.append(strValueOf3);
        sb.append("}");
        return sb.toString();
    }
}
