package com.oplus.aiunit.vision;

import androidx.constraintlayout.motion.widget.Key;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMaterial;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.JsonValue;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.qcc;

/* loaded from: classes9.dex */
public class za8 extends qcc<qcc.a> {
    public final fb1 d;
    public final Quaternion e;

    public za8(fb1 fb1Var, um7 um7Var) {
        super(um7Var);
        this.e = new Quaternion();
        this.d = fb1Var;
    }

    public static /* synthetic */ String[] j(int i) {
        return new String[i];
    }

    public static /* synthetic */ Matrix4[] k(int i) {
        return new Matrix4[i];
    }

    public static /* synthetic */ vcc[] l(int i) {
        return new vcc[i];
    }

    public static /* synthetic */ cco[] m(int i) {
        return new cco[i];
    }

    @Override // com.oplus.aiunit.vision.qcc
    public occ h(rm7 rm7Var, qcc.a aVar) {
        return s(rm7Var);
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [T, com.badlogic.gdx.math.Quaternion] */
    /* JADX WARN: Type inference failed for: r15v5, types: [T, com.badlogic.gdx.math.Vector3] */
    /* JADX WARN: Type inference failed for: r8v7, types: [T, com.badlogic.gdx.math.Quaternion] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.badlogic.gdx.math.Vector3] */
    /* JADX WARN: Type inference failed for: r9v6, types: [T, com.badlogic.gdx.math.Vector3] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, com.badlogic.gdx.math.Vector3] */
    public void n(occ occVar, JsonValue jsonValue) {
        occ occVar2 = occVar;
        JsonValue jsonValueN = jsonValue.n("animations");
        if (jsonValueN == null) {
            return;
        }
        occVar2.f.e(jsonValueN.s);
        JsonValue jsonValue2 = jsonValueN.n;
        while (jsonValue2 != null) {
            JsonValue jsonValueN2 = jsonValue2.n("bones");
            if (jsonValueN2 != null) {
                lcc lccVar = new lcc();
                occVar2.f.a(lccVar);
                lccVar.b.e(jsonValueN2.s);
                lccVar.a = jsonValue2.r("id");
                for (JsonValue jsonValue3 = jsonValueN2.n; jsonValue3 != null; jsonValue3 = jsonValue3.q) {
                    xcc xccVar = new xcc();
                    lccVar.b.a(xccVar);
                    xccVar.a = jsonValue3.r("boneId");
                    JsonValue jsonValueN3 = jsonValue3.n("keyframes");
                    float f = 0.0f;
                    int i = 2;
                    int i2 = 1;
                    int i3 = 0;
                    int i4 = 3;
                    if (jsonValueN3 == null || !jsonValueN3.v()) {
                        JsonValue jsonValueN4 = jsonValue3.n("translation");
                        if (jsonValueN4 != null && jsonValueN4.v()) {
                            bn0<ycc<Vector3>> bn0Var = new bn0<>();
                            xccVar.b = bn0Var;
                            bn0Var.e(jsonValueN4.s);
                            for (JsonValue jsonValue4 = jsonValueN4.n; jsonValue4 != null; jsonValue4 = jsonValue4.q) {
                                ycc<Vector3> yccVar = new ycc<>();
                                xccVar.b.a(yccVar);
                                yccVar.a = jsonValue4.p("keytime", 0.0f) / 1000.0f;
                                JsonValue jsonValueN5 = jsonValue4.n("value");
                                if (jsonValueN5 != null && jsonValueN5.s >= 3) {
                                    yccVar.b = new Vector3(jsonValueN5.getFloat(0), jsonValueN5.getFloat(1), jsonValueN5.getFloat(2));
                                }
                            }
                        }
                        JsonValue jsonValueN6 = jsonValue3.n(Key.ROTATION);
                        if (jsonValueN6 != null && jsonValueN6.v()) {
                            bn0<ycc<Quaternion>> bn0Var2 = new bn0<>();
                            xccVar.c = bn0Var2;
                            bn0Var2.e(jsonValueN6.s);
                            for (JsonValue jsonValue5 = jsonValueN6.n; jsonValue5 != null; jsonValue5 = jsonValue5.q) {
                                ycc<Quaternion> yccVar2 = new ycc<>();
                                xccVar.c.a(yccVar2);
                                yccVar2.a = jsonValue5.p("keytime", 0.0f) / 1000.0f;
                                JsonValue jsonValueN7 = jsonValue5.n("value");
                                if (jsonValueN7 != null && jsonValueN7.s >= 4) {
                                    yccVar2.b = new Quaternion(jsonValueN7.getFloat(0), jsonValueN7.getFloat(1), jsonValueN7.getFloat(2), jsonValueN7.getFloat(3));
                                }
                            }
                        }
                        JsonValue jsonValueN8 = jsonValue3.n("scaling");
                        if (jsonValueN8 != null && jsonValueN8.v()) {
                            bn0<ycc<Vector3>> bn0Var3 = new bn0<>();
                            xccVar.d = bn0Var3;
                            bn0Var3.e(jsonValueN8.s);
                            for (JsonValue jsonValue6 = jsonValueN8.n; jsonValue6 != null; jsonValue6 = jsonValue6.q) {
                                ycc<Vector3> yccVar3 = new ycc<>();
                                xccVar.d.a(yccVar3);
                                yccVar3.a = jsonValue6.p("keytime", 0.0f) / 1000.0f;
                                JsonValue jsonValueN9 = jsonValue6.n("value");
                                if (jsonValueN9 != null && jsonValueN9.s >= 3) {
                                    yccVar3.b = new Vector3(jsonValueN9.getFloat(0), jsonValueN9.getFloat(1), jsonValueN9.getFloat(2));
                                }
                            }
                        }
                    } else {
                        JsonValue jsonValue7 = jsonValueN3.n;
                        while (jsonValue7 != null) {
                            float fP = jsonValue7.p("keytime", f) / 1000.0f;
                            JsonValue jsonValueN10 = jsonValue7.n("translation");
                            if (jsonValueN10 != null && jsonValueN10.s == i4) {
                                if (xccVar.b == null) {
                                    xccVar.b = new bn0<>();
                                }
                                ycc<Vector3> yccVar4 = new ycc<>();
                                yccVar4.a = fP;
                                yccVar4.b = new Vector3(jsonValueN10.getFloat(i3), jsonValueN10.getFloat(i2), jsonValueN10.getFloat(i));
                                xccVar.b.a(yccVar4);
                            }
                            JsonValue jsonValueN11 = jsonValue7.n(Key.ROTATION);
                            if (jsonValueN11 != null && jsonValueN11.s == 4) {
                                if (xccVar.c == null) {
                                    xccVar.c = new bn0<>();
                                }
                                ycc<Quaternion> yccVar5 = new ycc<>();
                                yccVar5.a = fP;
                                yccVar5.b = new Quaternion(jsonValueN11.getFloat(0), jsonValueN11.getFloat(i2), jsonValueN11.getFloat(i), jsonValueN11.getFloat(3));
                                xccVar.c.a(yccVar5);
                            }
                            JsonValue jsonValueN12 = jsonValue7.n("scale");
                            if (jsonValueN12 != null && jsonValueN12.s == 3) {
                                if (xccVar.d == null) {
                                    xccVar.d = new bn0<>();
                                }
                                ycc<Vector3> yccVar6 = new ycc<>();
                                yccVar6.a = fP;
                                yccVar6.b = new Vector3(jsonValueN12.getFloat(0), jsonValueN12.getFloat(1), jsonValueN12.getFloat(2));
                                xccVar.d.a(yccVar6);
                            }
                            jsonValue7 = jsonValue7.q;
                            f = 0.0f;
                            i = 2;
                            i2 = 1;
                            i3 = 0;
                            i4 = 3;
                        }
                    }
                }
            }
            jsonValue2 = jsonValue2.q;
            occVar2 = occVar;
        }
    }

    public cco[] o(JsonValue jsonValue) {
        bn0 bn0Var = new bn0();
        int i = 0;
        int i2 = 0;
        for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
            String strL = jsonValue2.l();
            if (strL.equals("POSITION")) {
                bn0Var.a(cco.f());
            } else if (strL.equals("NORMAL")) {
                bn0Var.a(cco.e());
            } else if (strL.equals("COLOR")) {
                bn0Var.a(cco.d());
            } else if (strL.equals("COLORPACKED")) {
                bn0Var.a(cco.c());
            } else if (strL.equals("TANGENT")) {
                bn0Var.a(cco.g());
            } else if (strL.equals("BINORMAL")) {
                bn0Var.a(cco.a());
            } else if (strL.startsWith("TEXCOORD")) {
                bn0Var.a(cco.h(i));
                i++;
            } else {
                if (!strL.startsWith("BLENDWEIGHT")) {
                    throw new GdxRuntimeException("Unknown vertex attribute '" + strL + "', should be one of position, normal, uv, tangent or binormal");
                }
                bn0Var.a(cco.b(i2));
                i2++;
            }
        }
        return (cco[]) bn0Var.n(new in0() { // from class: com.oplus.aiunit.vision.ya8
            @Override // com.oplus.aiunit.vision.in0
            public final Object get(int i3) {
                return za8.m(i3);
            }
        });
    }

    public ff3 p(JsonValue jsonValue) {
        if (jsonValue.s >= 3) {
            return new ff3(jsonValue.getFloat(0), jsonValue.getFloat(1), jsonValue.getFloat(2), 1.0f);
        }
        throw new GdxRuntimeException("Expected Color values <> than three.");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(occ occVar, JsonValue jsonValue, String str) {
        String str2;
        JsonValue jsonValueN = jsonValue.n("materials");
        if (jsonValueN == null) {
            return;
        }
        occVar.d.e(jsonValueN.s);
        for (JsonValue jsonValue2 = jsonValueN.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
            ModelMaterial modelMaterial = new ModelMaterial();
            String strS = jsonValue2.s("id", null);
            if (strS == null) {
                throw new GdxRuntimeException("Material needs an id.");
            }
            modelMaterial.a = strS;
            JsonValue jsonValueN2 = jsonValue2.n("diffuse");
            if (jsonValueN2 != null) {
                modelMaterial.c = p(jsonValueN2);
            }
            JsonValue jsonValueN3 = jsonValue2.n("ambient");
            if (jsonValueN3 != null) {
                modelMaterial.b = p(jsonValueN3);
            }
            JsonValue jsonValueN4 = jsonValue2.n("emissive");
            if (jsonValueN4 != null) {
                modelMaterial.e = p(jsonValueN4);
            }
            JsonValue jsonValueN5 = jsonValue2.n("specular");
            if (jsonValueN5 != null) {
                modelMaterial.d = p(jsonValueN5);
            }
            JsonValue jsonValueN6 = jsonValue2.n("reflection");
            if (jsonValueN6 != null) {
                modelMaterial.f = p(jsonValueN6);
            }
            modelMaterial.g = jsonValue2.p("shininess", 0.0f);
            modelMaterial.h = jsonValue2.p("opacity", 1.0f);
            JsonValue jsonValueN7 = jsonValue2.n("textures");
            if (jsonValueN7 != null) {
                for (JsonValue jsonValue3 = jsonValueN7.n; jsonValue3 != null; jsonValue3 = jsonValue3.q) {
                    bdc bdcVar = new bdc();
                    String strS2 = jsonValue3.s("id", null);
                    if (strS2 == null) {
                        throw new GdxRuntimeException("Texture has no id.");
                    }
                    bdcVar.a = strS2;
                    String strS3 = jsonValue3.s("filename", null);
                    if (strS3 == null) {
                        throw new GdxRuntimeException("Texture needs filename.");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    if (str.length() != 0) {
                        str2 = str.endsWith("/") ? "" : "/";
                    }
                    sb.append(str2);
                    sb.append(strS3);
                    bdcVar.b = sb.toString();
                    bdcVar.c = x(jsonValue3.n("uvTranslation"), 0.0f, 0.0f);
                    bdcVar.d = x(jsonValue3.n("uvScaling"), 1.0f, 1.0f);
                    String strS4 = jsonValue3.s("type", null);
                    if (strS4 == null) {
                        throw new GdxRuntimeException("Texture needs type.");
                    }
                    bdcVar.e = v(strS4);
                    if (modelMaterial.i == null) {
                        modelMaterial.i = new bn0<>();
                    }
                    modelMaterial.i.a(bdcVar);
                }
            }
            occVar.d.a(modelMaterial);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r(occ occVar, JsonValue jsonValue) {
        JsonValue jsonValueN = jsonValue.n("meshes");
        if (jsonValueN != null) {
            occVar.c.e(jsonValueN.s);
            for (JsonValue jsonValue2 = jsonValueN.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
                ucc uccVar = new ucc();
                uccVar.a = jsonValue2.s("id", "");
                uccVar.b = o(jsonValue2.M("attributes"));
                uccVar.c = jsonValue2.M("vertices").g();
                JsonValue jsonValueM = jsonValue2.M("parts");
                bn0 bn0Var = new bn0();
                for (JsonValue jsonValue3 = jsonValueM.n; jsonValue3 != null; jsonValue3 = jsonValue3.q) {
                    vcc vccVar = new vcc();
                    String strS = jsonValue3.s("id", null);
                    if (strS == null) {
                        throw new GdxRuntimeException("Not id given for mesh part");
                    }
                    bn0.b it = bn0Var.iterator();
                    while (it.hasNext()) {
                        if (((vcc) it.next()).a.equals(strS)) {
                            throw new GdxRuntimeException("Mesh part with id '" + strS + "' already in defined");
                        }
                    }
                    vccVar.a = strS;
                    String strS2 = jsonValue3.s("type", null);
                    if (strS2 == null) {
                        throw new GdxRuntimeException("No primitive type given for mesh part '" + strS + "'");
                    }
                    vccVar.c = w(strS2);
                    vccVar.b = jsonValue3.M("indices").k();
                    bn0Var.a(vccVar);
                }
                uccVar.d = (vcc[]) bn0Var.n(new in0() { // from class: com.oplus.aiunit.vision.va8
                    @Override // com.oplus.aiunit.vision.in0
                    public final Object get(int i) {
                        return za8.l(i);
                    }
                });
                occVar.c.a(uccVar);
            }
        }
    }

    public occ s(rm7 rm7Var) {
        JsonValue jsonValueA = this.d.a(rm7Var);
        occ occVar = new occ();
        JsonValue jsonValueM = jsonValueA.M("version");
        occVar.b[0] = jsonValueM.q(0);
        occVar.b[1] = jsonValueM.q(1);
        short[] sArr = occVar.b;
        if (sArr[0] != 0 || sArr[1] != 1) {
            throw new GdxRuntimeException("Model version not supported");
        }
        occVar.a = jsonValueA.s("id", "");
        r(occVar, jsonValueA);
        q(occVar, jsonValueA, rm7Var.i().j());
        t(occVar, jsonValueA);
        n(occVar, jsonValueA);
        return occVar;
    }

    public bn0<wcc> t(occ occVar, JsonValue jsonValue) {
        JsonValue jsonValueN = jsonValue.n("nodes");
        if (jsonValueN != null) {
            occVar.e.e(jsonValueN.s);
            for (JsonValue jsonValue2 = jsonValueN.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
                occVar.e.a(u(jsonValue2));
            }
        }
        return occVar.e;
    }

    public wcc u(JsonValue jsonValue) {
        char c;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        wcc wccVar = new wcc();
        String str3 = null;
        String strS = jsonValue.s("id", null);
        if (strS == null) {
            throw new GdxRuntimeException("Node id missing.");
        }
        wccVar.a = strS;
        String str4 = "translation";
        JsonValue jsonValueN = jsonValue.n("translation");
        char c2 = 3;
        if (jsonValueN != null && jsonValueN.s != 3) {
            throw new GdxRuntimeException("Node translation incomplete");
        }
        int i4 = 0;
        boolean z = true;
        wccVar.b = jsonValueN == null ? null : new Vector3(jsonValueN.getFloat(0), jsonValueN.getFloat(1), jsonValueN.getFloat(2));
        String str5 = Key.ROTATION;
        JsonValue jsonValueN2 = jsonValue.n(Key.ROTATION);
        if (jsonValueN2 != null && jsonValueN2.s != 4) {
            throw new GdxRuntimeException("Node rotation incomplete");
        }
        wccVar.c = jsonValueN2 == null ? null : new Quaternion(jsonValueN2.getFloat(0), jsonValueN2.getFloat(1), jsonValueN2.getFloat(2), jsonValueN2.getFloat(3));
        JsonValue jsonValueN3 = jsonValue.n("scale");
        if (jsonValueN3 != null && jsonValueN3.s != 3) {
            throw new GdxRuntimeException("Node scale incomplete");
        }
        wccVar.d = jsonValueN3 == null ? null : new Vector3(jsonValueN3.getFloat(0), jsonValueN3.getFloat(1), jsonValueN3.getFloat(2));
        String strS2 = jsonValue.s("mesh", null);
        if (strS2 != null) {
            wccVar.e = strS2;
        }
        JsonValue jsonValueN4 = jsonValue.n("parts");
        if (jsonValueN4 != null) {
            wccVar.f = new zcc[jsonValueN4.s];
            JsonValue jsonValue2 = jsonValueN4.n;
            int i5 = 0;
            while (jsonValue2 != null) {
                zcc zccVar = new zcc();
                String strS3 = jsonValue2.s("meshpartid", str3);
                String strS4 = jsonValue2.s("materialid", str3);
                if (strS3 == null || strS4 == null) {
                    throw new GdxRuntimeException("Node " + strS + " part is missing meshPartId or materialId");
                }
                zccVar.a = strS4;
                zccVar.b = strS3;
                JsonValue jsonValueN5 = jsonValue2.n("bones");
                if (jsonValueN5 != null) {
                    zccVar.c = new com.badlogic.gdx.utils.a<>(z, jsonValueN5.s, new in0() { // from class: com.oplus.aiunit.vision.wa8
                        @Override // com.oplus.aiunit.vision.in0
                        public final Object get(int i6) {
                            return za8.j(i6);
                        }
                    }, new in0() { // from class: com.oplus.aiunit.vision.xa8
                        @Override // com.oplus.aiunit.vision.in0
                        public final Object get(int i6) {
                            return za8.k(i6);
                        }
                    });
                    JsonValue jsonValue3 = jsonValueN5.n;
                    while (jsonValue3 != null) {
                        String strS5 = jsonValue3.s("node", null);
                        if (strS5 == null) {
                            throw new GdxRuntimeException("Bone node ID missing");
                        }
                        Matrix4 matrix4 = new Matrix4();
                        JsonValue jsonValueN6 = jsonValue3.n(str4);
                        if (jsonValueN6 == null || jsonValueN6.s < 3) {
                            str = str4;
                        } else {
                            str = str4;
                            matrix4.translate(jsonValueN6.getFloat(0), jsonValueN6.getFloat(1), jsonValueN6.getFloat(2));
                        }
                        JsonValue jsonValueN7 = jsonValue3.n(str5);
                        if (jsonValueN7 == null || jsonValueN7.s < 4) {
                            str2 = str5;
                            i2 = i5;
                            i3 = 3;
                        } else {
                            str2 = str5;
                            i2 = i5;
                            i3 = 3;
                            matrix4.rotate(this.e.set(jsonValueN7.getFloat(0), jsonValueN7.getFloat(1), jsonValueN7.getFloat(2), jsonValueN7.getFloat(3)));
                        }
                        JsonValue jsonValueN8 = jsonValue3.n("scale");
                        if (jsonValueN8 != null && jsonValueN8.s >= i3) {
                            matrix4.scale(jsonValueN8.getFloat(0), jsonValueN8.getFloat(1), jsonValueN8.getFloat(2));
                        }
                        zccVar.c.e(strS5, matrix4);
                        jsonValue3 = jsonValue3.q;
                        str4 = str;
                        str5 = str2;
                        i5 = i2;
                    }
                    i = 0;
                    c = 3;
                } else {
                    c = c2;
                    i = i4;
                }
                String str6 = str4;
                String str7 = str5;
                int i6 = i5;
                wccVar.f[i6] = zccVar;
                jsonValue2 = jsonValue2.q;
                i5 = i6 + 1;
                i4 = i;
                c2 = c;
                str4 = str6;
                str5 = str7;
                str3 = null;
                z = true;
            }
        }
        int i7 = i4;
        JsonValue jsonValueN9 = jsonValue.n("children");
        if (jsonValueN9 != null) {
            wccVar.g = new wcc[jsonValueN9.s];
            JsonValue jsonValue4 = jsonValueN9.n;
            int i8 = i7;
            while (jsonValue4 != null) {
                wccVar.g[i8] = u(jsonValue4);
                jsonValue4 = jsonValue4.q;
                i8++;
            }
        }
        return wccVar;
    }

    public int v(String str) {
        if (str.equalsIgnoreCase("AMBIENT")) {
            return 4;
        }
        if (str.equalsIgnoreCase("BUMP")) {
            return 8;
        }
        if (str.equalsIgnoreCase("DIFFUSE")) {
            return 2;
        }
        if (str.equalsIgnoreCase("EMISSIVE")) {
            return 3;
        }
        if (str.equalsIgnoreCase("NONE")) {
            return 1;
        }
        if (str.equalsIgnoreCase("NORMAL")) {
            return 7;
        }
        if (str.equalsIgnoreCase("REFLECTION")) {
            return 10;
        }
        if (str.equalsIgnoreCase("SHININESS")) {
            return 6;
        }
        if (str.equalsIgnoreCase("SPECULAR")) {
            return 5;
        }
        return str.equalsIgnoreCase("TRANSPARENCY") ? 9 : 0;
    }

    public int w(String str) {
        if (str.equals("TRIANGLES")) {
            return 4;
        }
        if (str.equals("LINES")) {
            return 1;
        }
        if (str.equals("POINTS")) {
            return 0;
        }
        if (str.equals("TRIANGLE_STRIP")) {
            return 5;
        }
        if (str.equals("LINE_STRIP")) {
            return 3;
        }
        throw new GdxRuntimeException("Unknown primitive type '" + str + "', should be one of triangle, trianglestrip, line, linestrip or point");
    }

    public Vector2 x(JsonValue jsonValue, float f, float f2) {
        if (jsonValue == null) {
            return new Vector2(f, f2);
        }
        if (jsonValue.s == 2) {
            return new Vector2(jsonValue.getFloat(0), jsonValue.getFloat(1));
        }
        throw new GdxRuntimeException("Expected Vector2 values <> than two.");
    }
}
