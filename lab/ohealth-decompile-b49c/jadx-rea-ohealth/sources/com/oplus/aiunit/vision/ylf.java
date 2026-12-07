package com.oplus.aiunit.vision;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* loaded from: classes.dex */
public interface ylf {
    m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    m2h b(xk1 xk1Var) throws NotFoundException, ChecksumException, FormatException;

    void reset();
}
