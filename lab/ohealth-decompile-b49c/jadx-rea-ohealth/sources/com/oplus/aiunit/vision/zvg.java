package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class zvg {
    public static final Map d = new EnumMap(BaseModel.class);

    @NonNull
    @VisibleForTesting
    public static final Map e = new EnumMap(BaseModel.class);

    @Nullable
    public final String a;

    @Nullable
    public final BaseModel b;
    public final ModelType c;

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zvg)) {
            return false;
        }
        zvg zvgVar = (zvg) obj;
        return icd.a(this.a, zvgVar.a) && icd.a(this.b, zvgVar.b) && icd.a(this.c, zvgVar.c);
    }

    public int hashCode() {
        return icd.b(this.a, this.b, this.c);
    }

    @NonNull
    public String toString() {
        eus eusVarA = pvs.a("RemoteModel");
        eusVarA.a("modelName", this.a);
        eusVarA.a("baseModel", this.b);
        eusVarA.a("modelType", this.c);
        return eusVarA.toString();
    }
}
