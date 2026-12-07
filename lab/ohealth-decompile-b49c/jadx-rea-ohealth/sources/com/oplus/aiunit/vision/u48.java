package com.oplus.aiunit.vision;

import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import java.io.InputStream;

/* loaded from: classes12.dex */
public abstract class u48 implements o93 {
    @Override // com.oplus.aiunit.vision.ogl
    public void a(int i) {
        o().a(i);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void b(int i) {
        o().b(i);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void c(int i) {
        o().c(i);
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void d(InputStream inputStream) {
        o().d(inputStream);
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void e(qq3 qq3Var) {
        o().e(qq3Var);
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void f() {
        o().f();
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void flush() {
        o().flush();
    }

    @Override // com.oplus.aiunit.vision.o93
    public void g(boolean z) {
        o().g(z);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void h(p8a p8aVar) {
        o().h(p8aVar);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void i(Status status) {
        o().i(status);
    }

    @Override // com.oplus.aiunit.vision.ogl
    public boolean isReady() {
        return o().isReady();
    }

    @Override // com.oplus.aiunit.vision.o93
    public void j() {
        o().j();
    }

    @Override // com.oplus.aiunit.vision.o93
    public void k(s85 s85Var) {
        o().k(s85Var);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void l(k75 k75Var) {
        o().l(k75Var);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void m(String str) {
        o().m(str);
    }

    @Override // com.oplus.aiunit.vision.o93
    public void n(ClientStreamListener clientStreamListener) {
        o().n(clientStreamListener);
    }

    public abstract o93 o();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", o()).toString();
    }
}
