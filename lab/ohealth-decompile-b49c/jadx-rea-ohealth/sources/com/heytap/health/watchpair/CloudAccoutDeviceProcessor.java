package com.heytap.health.watchpair;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.mr5;
import com.oplus.aiunit.vision.tp5;
import com.oplus.aiunit.vision.xim;

/* loaded from: classes2.dex */
public class CloudAccoutDeviceProcessor {
    public static String a = xim.i();

    public class a extends mr5 {
        public final /* synthetic */ mr5 a;

        public a(mr5 mr5Var) {
            this.a = mr5Var;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable th, String str) {
            super.b(th, str);
            this.a.b(th, str);
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object obj) {
            super.c(obj);
            this.a.c(obj);
        }
    }

    public static void a(String str, String str2, mr5 mr5Var) {
        tp5.a().h(str, str2, new a(mr5Var));
    }

    public static class NetThrowable extends Throwable {
        private int errCode;

        public NetThrowable(int i) {
            this.errCode = i;
        }

        public int getErrCode() {
            return this.errCode;
        }

        public NetThrowable(int i, @Nullable @org.jetbrains.annotations.Nullable String str) {
            super(str);
            this.errCode = i;
        }

        public NetThrowable(int i, @Nullable @org.jetbrains.annotations.Nullable String str, @Nullable @org.jetbrains.annotations.Nullable Throwable th) {
            super(str, th);
            this.errCode = i;
        }

        public NetThrowable(int i, @Nullable @org.jetbrains.annotations.Nullable Throwable th) {
            super(th);
            this.errCode = i;
        }

        public NetThrowable(int i, @Nullable @org.jetbrains.annotations.Nullable String str, @Nullable @org.jetbrains.annotations.Nullable Throwable th, boolean z, boolean z2) {
            super(str, th, z, z2);
            this.errCode = i;
        }
    }
}
