package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.g3d.model.data.ModelMaterial;
import com.oplus.aiunit.vision.bn0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes9.dex */
public class ujc {
    public bn0<ModelMaterial> a = new bn0<>();

    public static class a {
        public String a = "default";
        public ff3 b;
        public ff3 c;
        public ff3 d;
        public float e;
        public float f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;

        public a() {
            c();
        }

        public final void a(ModelMaterial modelMaterial, String str, int i) {
            if (str != null) {
                bdc bdcVar = new bdc();
                bdcVar.e = i;
                bdcVar.b = str;
                if (modelMaterial.i == null) {
                    modelMaterial.i = new bn0<>(1);
                }
                modelMaterial.i.a(bdcVar);
            }
        }

        public ModelMaterial b() {
            ModelMaterial modelMaterial = new ModelMaterial();
            modelMaterial.a = this.a;
            modelMaterial.b = this.b == null ? null : new ff3(this.b);
            modelMaterial.c = new ff3(this.c);
            modelMaterial.d = new ff3(this.d);
            modelMaterial.h = this.e;
            modelMaterial.g = this.f;
            a(modelMaterial, this.g, 9);
            a(modelMaterial, this.h, 4);
            a(modelMaterial, this.i, 2);
            a(modelMaterial, this.k, 5);
            a(modelMaterial, this.j, 6);
            return modelMaterial;
        }

        public void c() {
            this.b = null;
            ff3 ff3Var = ff3.e;
            this.c = ff3Var;
            this.d = ff3Var;
            this.e = 1.0f;
            this.f = 0.0f;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
        }
    }

    public ModelMaterial a(String str) {
        bn0.b<ModelMaterial> it = this.a.iterator();
        while (it.hasNext()) {
            ModelMaterial next = it.next();
            if (next.a.equals(str)) {
                return next;
            }
        }
        ModelMaterial modelMaterial = new ModelMaterial();
        modelMaterial.a = str;
        modelMaterial.c = new ff3(ff3.e);
        this.a.a(modelMaterial);
        return modelMaterial;
    }

    public void b(rm7 rm7Var) throws IOException {
        a aVar = new a();
        if (rm7Var == null || !rm7Var.c()) {
            return;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(rm7Var.m()), 4096);
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    this.a.a(aVar.b());
                    return;
                }
                if (line.length() > 0 && line.charAt(0) == '\t') {
                    line = line.substring(1).trim();
                }
                String[] strArrSplit = line.split("\\s+");
                if (strArrSplit[0].length() != 0 && strArrSplit[0].charAt(0) != '#') {
                    String lowerCase = strArrSplit[0].toLowerCase();
                    if (lowerCase.equals("newmtl")) {
                        this.a.a(aVar.b());
                        if (strArrSplit.length > 1) {
                            String str = strArrSplit[1];
                            aVar.a = str;
                            aVar.a = str.replace('.', '_');
                        } else {
                            aVar.a = "default";
                        }
                        aVar.c();
                    } else if (lowerCase.equals("ka")) {
                        aVar.b = c(strArrSplit);
                    } else if (lowerCase.equals("kd")) {
                        aVar.c = c(strArrSplit);
                    } else if (lowerCase.equals("ks")) {
                        aVar.d = c(strArrSplit);
                    } else if (lowerCase.equals("tr") || lowerCase.equals("d")) {
                        aVar.e = Float.parseFloat(strArrSplit[1]);
                    } else if (lowerCase.equals("ns")) {
                        aVar.f = Float.parseFloat(strArrSplit[1]);
                    } else if (lowerCase.equals("map_d")) {
                        aVar.g = rm7Var.i().a(strArrSplit[1]).j();
                    } else if (lowerCase.equals("map_ka")) {
                        aVar.h = rm7Var.i().a(strArrSplit[1]).j();
                    } else if (lowerCase.equals("map_kd")) {
                        aVar.i = rm7Var.i().a(strArrSplit[1]).j();
                    } else if (lowerCase.equals("map_ks")) {
                        aVar.k = rm7Var.i().a(strArrSplit[1]).j();
                    } else if (lowerCase.equals("map_ns")) {
                        aVar.j = rm7Var.i().a(strArrSplit[1]).j();
                    }
                }
            } catch (IOException unused) {
                return;
            }
        }
    }

    public final ff3 c(String[] strArr) {
        return new ff3(Float.parseFloat(strArr[1]), Float.parseFloat(strArr[2]), Float.parseFloat(strArr[3]), strArr.length > 4 ? Float.parseFloat(strArr[4]) : 1.0f);
    }
}
