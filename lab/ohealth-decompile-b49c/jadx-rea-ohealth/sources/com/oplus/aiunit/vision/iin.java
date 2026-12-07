package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class iin {
    public static List<Toast> a = new ArrayList();

    public class a implements eli<Boolean> {
        public final /* synthetic */ String i;
        public final /* synthetic */ boolean j;

        public a(String str, boolean z) {
            this.i = str;
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            Toast toastMakeText = Toast.makeText(jf8.a(), this.i, !this.j ? 1 : 0);
            iin.a.add(toastMakeText);
            if (iin.a.size() > 1) {
                Toast toast = (Toast) iin.a.get(0);
                iin.a.remove(0);
                toast.cancel();
            }
            toastMakeText.show();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            f2b.g("ToastUtil", "[show onError] --> " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static void c(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.hin
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                vkiVar.onSuccess(Boolean.TRUE);
            }
        }).y(mqh.d()).t(oc0.b()).a(new a(str, z));
    }

    public static void d(String str) {
        c(str, false);
    }

    public static void e(String str) {
        c(str, true);
    }
}
