package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ra6;
import java.io.File;

/* loaded from: classes9.dex */
public class tv4<DataType> implements ra6.b {
    public final mw6<DataType> a;
    public final DataType b;
    public final npd c;

    public tv4(mw6<DataType> mw6Var, DataType datatype, npd npdVar) {
        this.a = mw6Var;
        this.b = datatype;
        this.c = npdVar;
    }

    @Override // com.oplus.aiunit.vision.ra6.b
    public boolean a(@NonNull File file) {
        return this.a.b(this.b, file, this.c);
    }
}
