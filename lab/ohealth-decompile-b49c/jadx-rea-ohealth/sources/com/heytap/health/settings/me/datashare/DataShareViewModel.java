package com.heytap.health.settings.me.datashare;

import android.content.Context;
import android.content.res.Resources;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k05;
import com.oplus.aiunit.vision.m05;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class DataShareViewModel extends BaseViewModel {
    public m05 j;

    public DataShareViewModel(Context context) {
        this.j = new m05(context);
    }

    public List<k05> o() throws Resources.NotFoundException {
        List<k05> listA = this.j.a();
        StringBuilder sb = new StringBuilder();
        sb.append("start | item size=");
        sb.append(listA == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(listA.size()));
        f2b.o("DataShareViewModel", sb.toString());
        return listA;
    }
}
