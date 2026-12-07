package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class uc5 implements n85 {
    public Collection<BarcodeFormat> a;
    public Map<DecodeHintType, ?> b;
    public String c;
    public int d;

    public uc5() {
    }

    @Override // com.oplus.aiunit.vision.n85
    public l85 a(Map<DecodeHintType, ?> map) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map<DecodeHintType, ?> map2 = this.b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<BarcodeFormat> collection = this.a;
        if (collection != null) {
            enumMap.put((EnumMap) DecodeHintType.POSSIBLE_FORMATS, (DecodeHintType) collection);
        }
        String str = this.c;
        if (str != null) {
            enumMap.put((EnumMap) DecodeHintType.CHARACTER_SET, (DecodeHintType) str);
        }
        fkc fkcVar = new fkc();
        fkcVar.e(enumMap);
        int i = this.d;
        return i != 0 ? i != 1 ? i != 2 ? new l85(fkcVar) : new gac(fkcVar) : new dga(fkcVar) : new l85(fkcVar);
    }

    public uc5(Collection<BarcodeFormat> collection, Map<DecodeHintType, ?> map, String str, int i) {
        this.a = collection;
        this.b = map;
        this.c = str;
        this.d = i;
    }
}
