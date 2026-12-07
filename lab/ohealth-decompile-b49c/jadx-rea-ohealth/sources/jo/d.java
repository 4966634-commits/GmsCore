package jo;

import com.oplus.aiunit.vision.si3;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class d extends si3 {
    @Override // com.oplus.aiunit.vision.si3, com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.d());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.si3
    public String m() {
        return "https://aps-sport.health.heytapmobile.com/sporthealth/";
    }
}
