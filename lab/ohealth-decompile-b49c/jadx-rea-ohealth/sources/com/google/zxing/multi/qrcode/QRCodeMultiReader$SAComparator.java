package com.google.zxing.multi.qrcode;

import com.google.zxing.ResultMetadataType;
import com.oplus.aiunit.vision.m2h;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes9.dex */
final class QRCodeMultiReader$SAComparator implements Comparator<m2h>, Serializable {
    private QRCodeMultiReader$SAComparator() {
    }

    @Override // java.util.Comparator
    public int compare(m2h m2hVar, m2h m2hVar2) {
        Map<ResultMetadataType, Object> mapD = m2hVar.d();
        ResultMetadataType resultMetadataType = ResultMetadataType.STRUCTURED_APPEND_SEQUENCE;
        return Integer.compare(((Integer) mapD.get(resultMetadataType)).intValue(), ((Integer) m2hVar2.d().get(resultMetadataType)).intValue());
    }
}
