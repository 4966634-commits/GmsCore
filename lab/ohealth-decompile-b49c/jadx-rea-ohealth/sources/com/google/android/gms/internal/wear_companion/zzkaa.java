package com.google.android.gms.internal.wear_companion;

import androidx.browser.trusted.sharing.ShareTarget;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;

/* loaded from: classes3.dex */
final class zzkaa {
    private static final Pattern zzx = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    private static final Pattern zzy = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
    final zzkaf zza;
    final Method zzb;
    final Annotation[] zzc;
    final Annotation[][] zzd;
    final Type[] zze;
    boolean zzf;
    boolean zzg;
    boolean zzh;
    boolean zzi;
    boolean zzj;
    boolean zzk;
    boolean zzl;
    boolean zzm;
    String zzn;
    boolean zzo;
    boolean zzp;
    boolean zzq;
    String zzr;
    Headers zzs;
    MediaType zzt;
    Set zzu;
    zzjzu[] zzv;
    boolean zzw;

    public zzkaa(zzkaf zzkafVar, Method method) {
        this.zza = zzkafVar;
        this.zzb = method;
        this.zzc = method.getAnnotations();
        this.zze = method.getGenericParameterTypes();
        this.zzd = method.getParameterAnnotations();
    }

    private final void zzb(String str, String str2, boolean z) {
        String str3 = this.zzn;
        if (str3 != null) {
            throw zzkam.zza(this.zzb, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }
        this.zzn = str;
        this.zzo = z;
        if (str2.isEmpty()) {
            return;
        }
        int iIndexOf = str2.indexOf(63);
        if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
            String strSubstring = str2.substring(iIndexOf + 1);
            if (zzx.matcher(strSubstring).find()) {
                throw zzkam.zza(this.zzb, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
            }
        }
        this.zzr = str2;
        Matcher matcher = zzx.matcher(str2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        this.zzu = linkedHashSet;
    }

    private final zzjzu zzc(int i, Type type, Annotation[] annotationArr, boolean z) {
        zzjzu zzjzuVar;
        zzjzu zzjztVar;
        zzjzu zzjzfVar;
        zzjzu zzjzmVar;
        int i2 = 0;
        if (annotationArr != null) {
            int i3 = 0;
            zzjzuVar = null;
            while (i3 < annotationArr.length) {
                Annotation annotation = annotationArr[i3];
                if (annotation instanceof zzkbr) {
                    zzd(i, type);
                    if (this.zzm) {
                        throw zzkam.zzc(this.zzb, i, "Multiple @Url method annotations found.", new Object[i2]);
                    }
                    if (this.zzi) {
                        throw zzkam.zzc(this.zzb, i, "@Path parameters may not be used with @Url.", new Object[i2]);
                    }
                    if (this.zzj) {
                        throw zzkam.zzc(this.zzb, i, "A @Url parameter must not come after a @Query.", new Object[i2]);
                    }
                    if (this.zzk) {
                        throw zzkam.zzc(this.zzb, i, "A @Url parameter must not come after a @QueryName.", new Object[i2]);
                    }
                    if (this.zzl) {
                        throw zzkam.zzc(this.zzb, i, "A @Url parameter must not come after a @QueryMap.", new Object[i2]);
                    }
                    if (this.zzr != null) {
                        throw zzkam.zzc(this.zzb, i, "@Url cannot be used with @%s URL", this.zzn);
                    }
                    this.zzm = true;
                    if (type != HttpUrl.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                        throw zzkam.zzc(this.zzb, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[i2]);
                    }
                    zzjztVar = new zzjzs(this.zzb, i);
                } else if (annotation instanceof zzkbl) {
                    zzd(i, type);
                    if (this.zzj) {
                        throw zzkam.zzc(this.zzb, i, "A @Path parameter must not come after a @Query.", new Object[i2]);
                    }
                    if (this.zzk) {
                        throw zzkam.zzc(this.zzb, i, "A @Path parameter must not come after a @QueryName.", new Object[i2]);
                    }
                    if (this.zzl) {
                        throw zzkam.zzc(this.zzb, i, "A @Path parameter must not come after a @QueryMap.", new Object[i2]);
                    }
                    if (this.zzm) {
                        throw zzkam.zzc(this.zzb, i, "@Path parameters may not be used with @Url.", new Object[i2]);
                    }
                    if (this.zzr == null) {
                        throw zzkam.zzc(this.zzb, i, "@Path can only be used with relative url on @%s", this.zzn);
                    }
                    this.zzi = true;
                    zzkbl zzkblVar = (zzkbl) annotation;
                    String strZza = zzkblVar.zza();
                    if (!zzy.matcher(strZza).matches()) {
                        throw zzkam.zzc(this.zzb, i, "@Path parameter name must match %s. Found: %s", zzx.pattern(), strZza);
                    }
                    if (!this.zzu.contains(strZza)) {
                        throw zzkam.zzc(this.zzb, i, "URL \"%s\" does not contain \"{%s}\".", this.zzr, strZza);
                    }
                    zzjztVar = new zzjzn(this.zzb, i, strZza, this.zza.zze(type, annotationArr), zzkblVar.zzb());
                } else if (annotation instanceof zzkbm) {
                    zzd(i, type);
                    zzkbm zzkbmVar = (zzkbm) annotation;
                    String strZza2 = zzkbmVar.zza();
                    boolean zZzb = zzkbmVar.zzb();
                    Class clsZzd = zzkam.zzd(type);
                    this.zzj = true;
                    if (Iterable.class.isAssignableFrom(clsZzd)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw zzkam.zzc(this.zzb, i, zzf((byte) 9, (byte) 34, "<String>)", " must include generic type (e.g., ", clsZzd), new Object[i2]);
                        }
                        zzjztVar = new zzjzd(new zzjzo(strZza2, this.zza.zze(zzkam.zzm(i2, (ParameterizedType) type), annotationArr), zZzb));
                    } else if (clsZzd.isArray()) {
                        zzjztVar = new zzjze(new zzjzo(strZza2, this.zza.zze(zze(clsZzd.getComponentType()), annotationArr), zZzb));
                    } else {
                        zzjzmVar = new zzjzo(strZza2, this.zza.zze(type, annotationArr), zZzb);
                        zzjztVar = zzjzmVar;
                    }
                } else if (annotation instanceof zzkbo) {
                    zzd(i, type);
                    boolean zZza = ((zzkbo) annotation).zza();
                    Class clsZzd2 = zzkam.zzd(type);
                    this.zzk = true;
                    if (Iterable.class.isAssignableFrom(clsZzd2)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw zzkam.zzc(this.zzb, i, zzf((byte) 9, (byte) 34, "<String>)", " must include generic type (e.g., ", clsZzd2), new Object[i2]);
                        }
                        zzjztVar = new zzjzd(new zzjzq(this.zza.zze(zzkam.zzm(i2, (ParameterizedType) type), annotationArr), zZza));
                    } else if (clsZzd2.isArray()) {
                        zzjztVar = new zzjze(new zzjzq(this.zza.zze(zze(clsZzd2.getComponentType()), annotationArr), zZza));
                    } else {
                        zzjzfVar = new zzjzq(this.zza.zze(type, annotationArr), zZza);
                        zzjztVar = zzjzfVar;
                    }
                } else {
                    if (annotation instanceof zzkbn) {
                        zzd(i, type);
                        Class clsZzd3 = zzkam.zzd(type);
                        this.zzl = true;
                        if (!Map.class.isAssignableFrom(clsZzd3)) {
                            throw zzkam.zzc(this.zzb, i, "@QueryMap parameter type must be Map.", new Object[i2]);
                        }
                        Type typeZzh = zzkam.zzh(type, clsZzd3, Map.class);
                        if (!(typeZzh instanceof ParameterizedType)) {
                            throw zzkam.zzc(this.zzb, i, "Map must include generic types (e.g., Map<String, String>)", new Object[i2]);
                        }
                        ParameterizedType parameterizedType = (ParameterizedType) typeZzh;
                        Type typeZzm = zzkam.zzm(i2, parameterizedType);
                        if (typeZzm != String.class) {
                            throw zzkam.zzc(this.zzb, i, "@QueryMap keys must be of type String: ".concat(String.valueOf(typeZzm)), new Object[i2]);
                        }
                        zzjzmVar = new zzjzp(this.zzb, i, this.zza.zze(zzkam.zzm(1, parameterizedType), annotationArr), ((zzkbn) annotation).zza());
                    } else if (annotation instanceof zzkbb) {
                        zzd(i, type);
                        String strZza3 = ((zzkbb) annotation).zza();
                        Class clsZzd4 = zzkam.zzd(type);
                        if (Iterable.class.isAssignableFrom(clsZzd4)) {
                            if (!(type instanceof ParameterizedType)) {
                                throw zzkam.zzc(this.zzb, i, zzf((byte) 9, (byte) 34, "<String>)", " must include generic type (e.g., ", clsZzd4), new Object[i2]);
                            }
                            zzjztVar = new zzjzd(new zzjzi(strZza3, this.zza.zze(zzkam.zzm(i2, (ParameterizedType) type), annotationArr)));
                        } else if (clsZzd4.isArray()) {
                            zzjztVar = new zzjze(new zzjzi(strZza3, this.zza.zze(zze(clsZzd4.getComponentType()), annotationArr)));
                        } else {
                            zzjzfVar = new zzjzi(strZza3, this.zza.zze(type, annotationArr));
                            zzjztVar = zzjzfVar;
                        }
                    } else if (annotation instanceof zzkbc) {
                        if (type == Headers.class) {
                            zzjztVar = new zzjzk(this.zzb, i);
                        } else {
                            zzd(i, type);
                            Class clsZzd5 = zzkam.zzd(type);
                            if (!Map.class.isAssignableFrom(clsZzd5)) {
                                throw zzkam.zzc(this.zzb, i, "@HeaderMap parameter type must be Map.", new Object[i2]);
                            }
                            Type typeZzh2 = zzkam.zzh(type, clsZzd5, Map.class);
                            if (!(typeZzh2 instanceof ParameterizedType)) {
                                throw zzkam.zzc(this.zzb, i, "Map must include generic types (e.g., Map<String, String>)", new Object[i2]);
                            }
                            ParameterizedType parameterizedType2 = (ParameterizedType) typeZzh2;
                            Type typeZzm2 = zzkam.zzm(i2, parameterizedType2);
                            if (typeZzm2 != String.class) {
                                throw zzkam.zzc(this.zzb, i, "@HeaderMap keys must be of type String: ".concat(String.valueOf(typeZzm2)), new Object[i2]);
                            }
                            zzjzfVar = new zzjzj(this.zzb, i, this.zza.zze(zzkam.zzm(1, parameterizedType2), annotationArr));
                            zzjztVar = zzjzfVar;
                        }
                    } else if (annotation instanceof zzkav) {
                        zzd(i, type);
                        if (!this.zzp) {
                            throw zzkam.zzc(this.zzb, i, "@Field parameters can only be used with form encoding.", new Object[i2]);
                        }
                        zzkav zzkavVar = (zzkav) annotation;
                        String strZza4 = zzkavVar.zza();
                        boolean zZzb2 = zzkavVar.zzb();
                        this.zzf = true;
                        Class clsZzd6 = zzkam.zzd(type);
                        if (Iterable.class.isAssignableFrom(clsZzd6)) {
                            if (!(type instanceof ParameterizedType)) {
                                throw zzkam.zzc(this.zzb, i, zzf((byte) 9, (byte) 34, "<String>)", " must include generic type (e.g., ", clsZzd6), new Object[i2]);
                            }
                            zzjztVar = new zzjzd(new zzjzg(strZza4, this.zza.zze(zzkam.zzm(i2, (ParameterizedType) type), annotationArr), zZzb2));
                        } else if (clsZzd6.isArray()) {
                            zzjztVar = new zzjze(new zzjzg(strZza4, this.zza.zze(zze(clsZzd6.getComponentType()), annotationArr), zZzb2));
                        } else {
                            zzjzmVar = new zzjzg(strZza4, this.zza.zze(type, annotationArr), zZzb2);
                        }
                    } else if (annotation instanceof zzkaw) {
                        zzd(i, type);
                        if (!this.zzp) {
                            throw zzkam.zzc(this.zzb, i, "@FieldMap parameters can only be used with form encoding.", new Object[i2]);
                        }
                        Class clsZzd7 = zzkam.zzd(type);
                        if (!Map.class.isAssignableFrom(clsZzd7)) {
                            throw zzkam.zzc(this.zzb, i, "@FieldMap parameter type must be Map.", new Object[i2]);
                        }
                        Type typeZzh3 = zzkam.zzh(type, clsZzd7, Map.class);
                        if (!(typeZzh3 instanceof ParameterizedType)) {
                            throw zzkam.zzc(this.zzb, i, "Map must include generic types (e.g., Map<String, String>)", new Object[i2]);
                        }
                        ParameterizedType parameterizedType3 = (ParameterizedType) typeZzh3;
                        Type typeZzm3 = zzkam.zzm(i2, parameterizedType3);
                        if (typeZzm3 != String.class) {
                            throw zzkam.zzc(this.zzb, i, "@FieldMap keys must be of type String: ".concat(String.valueOf(typeZzm3)), new Object[i2]);
                        }
                        zzjyc zzjycVarZze = this.zza.zze(zzkam.zzm(1, parameterizedType3), annotationArr);
                        this.zzf = true;
                        zzjzmVar = new zzjzh(this.zzb, i, zzjycVarZze, ((zzkaw) annotation).zza());
                    } else if (annotation instanceof zzkbj) {
                        zzd(i, type);
                        if (!this.zzq) {
                            throw zzkam.zzc(this.zzb, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                        }
                        zzkbj zzkbjVar = (zzkbj) annotation;
                        this.zzg = true;
                        String strZza5 = zzkbjVar.zza();
                        Class clsZzd8 = zzkam.zzd(type);
                        if (!strZza5.isEmpty()) {
                            StringBuilder sb = new StringBuilder(strZza5.length() + 18);
                            sb.append("form-data; name=\"");
                            sb.append(strZza5);
                            sb.append("\"");
                            Headers headersOf = Headers.of("Content-Disposition", sb.toString(), "Content-Transfer-Encoding", zzkbjVar.zzb());
                            if (Iterable.class.isAssignableFrom(clsZzd8)) {
                                if (!(type instanceof ParameterizedType)) {
                                    throw zzkam.zzc(this.zzb, i, zzf((byte) 9, (byte) 34, "<String>)", " must include generic type (e.g., ", clsZzd8), new Object[0]);
                                }
                                Type typeZzm4 = zzkam.zzm(0, (ParameterizedType) type);
                                if (MultipartBody.Part.class.isAssignableFrom(zzkam.zzd(typeZzm4))) {
                                    throw zzkam.zzc(this.zzb, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                }
                                zzjztVar = new zzjzd(new zzjzl(this.zzb, i, headersOf, this.zza.zzc(null, typeZzm4, annotationArr, this.zzc)));
                            } else if (clsZzd8.isArray()) {
                                Class clsZze = zze(clsZzd8.getComponentType());
                                if (MultipartBody.Part.class.isAssignableFrom(clsZze)) {
                                    throw zzkam.zzc(this.zzb, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                }
                                zzjztVar = new zzjze(new zzjzl(this.zzb, i, headersOf, this.zza.zzc(null, clsZze, annotationArr, this.zzc)));
                            } else {
                                if (MultipartBody.Part.class.isAssignableFrom(clsZzd8)) {
                                    throw zzkam.zzc(this.zzb, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                }
                                zzjzmVar = new zzjzl(this.zzb, i, headersOf, this.zza.zzc(null, type, annotationArr, this.zzc));
                            }
                        } else if (Iterable.class.isAssignableFrom(clsZzd8)) {
                            if (!(type instanceof ParameterizedType)) {
                                throw zzkam.zzc(this.zzb, i, zzf((byte) 9, (byte) 34, "<String>)", " must include generic type (e.g., ", clsZzd8), new Object[0]);
                            }
                            if (!MultipartBody.Part.class.isAssignableFrom(zzkam.zzd(zzkam.zzm(0, (ParameterizedType) type)))) {
                                throw zzkam.zzc(this.zzb, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            zzjztVar = new zzjzd(zzjzr.zza);
                        } else if (clsZzd8.isArray()) {
                            if (!MultipartBody.Part.class.isAssignableFrom(clsZzd8.getComponentType())) {
                                throw zzkam.zzc(this.zzb, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            zzjztVar = new zzjze(zzjzr.zza);
                        } else {
                            if (!MultipartBody.Part.class.isAssignableFrom(clsZzd8)) {
                                throw zzkam.zzc(this.zzb, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            zzjztVar = zzjzr.zza;
                        }
                    } else if (annotation instanceof zzkbk) {
                        zzd(i, type);
                        if (!this.zzq) {
                            throw zzkam.zzc(this.zzb, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                        }
                        this.zzg = true;
                        Class clsZzd9 = zzkam.zzd(type);
                        if (!Map.class.isAssignableFrom(clsZzd9)) {
                            throw zzkam.zzc(this.zzb, i, "@PartMap parameter type must be Map.", new Object[0]);
                        }
                        Type typeZzh4 = zzkam.zzh(type, clsZzd9, Map.class);
                        if (!(typeZzh4 instanceof ParameterizedType)) {
                            throw zzkam.zzc(this.zzb, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                        }
                        ParameterizedType parameterizedType4 = (ParameterizedType) typeZzh4;
                        Type typeZzm5 = zzkam.zzm(0, parameterizedType4);
                        if (typeZzm5 != String.class) {
                            throw zzkam.zzc(this.zzb, i, "@PartMap keys must be of type String: ".concat(String.valueOf(typeZzm5)), new Object[0]);
                        }
                        Type typeZzm6 = zzkam.zzm(1, parameterizedType4);
                        if (MultipartBody.Part.class.isAssignableFrom(zzkam.zzd(typeZzm6))) {
                            throw zzkam.zzc(this.zzb, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                        }
                        zzjzmVar = new zzjzm(this.zzb, i, this.zza.zzc(null, typeZzm6, annotationArr, this.zzc), ((zzkbk) annotation).zza());
                    } else if (annotation instanceof zzkat) {
                        zzd(i, type);
                        if (this.zzp || this.zzq) {
                            throw zzkam.zzc(this.zzb, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                        }
                        if (this.zzh) {
                            throw zzkam.zzc(this.zzb, i, "Multiple @Body method annotations found.", new Object[0]);
                        }
                        try {
                            zzjyc zzjycVarZzc = this.zza.zzc(null, type, annotationArr, this.zzc);
                            this.zzh = true;
                            zzjzfVar = new zzjzf(this.zzb, i, zzjycVarZzc);
                            zzjztVar = zzjzfVar;
                        } catch (RuntimeException e) {
                            throw zzkam.zzb(this.zzb, e, i, "Unable to create @Body converter for %s", type);
                        }
                    } else if (annotation instanceof zzkbq) {
                        zzd(i, type);
                        Class clsZzd10 = zzkam.zzd(type);
                        for (int i4 = i - 1; i4 >= 0; i4--) {
                            zzjzu zzjzuVar2 = this.zzv[i4];
                            if ((zzjzuVar2 instanceof zzjzt) && ((zzjzt) zzjzuVar2).zza.equals(clsZzd10)) {
                                Method method = this.zzb;
                                String name = clsZzd10.getName();
                                int i5 = i4 + 1;
                                StringBuilder sb2 = new StringBuilder(name.length() + 38 + String.valueOf(i5).length() + 38);
                                sb2.append("@Tag type ");
                                sb2.append(name);
                                sb2.append(" is duplicate of parameter #");
                                sb2.append(i5);
                                sb2.append(" and would always overwrite its value.");
                                throw zzkam.zzc(method, i, sb2.toString(), new Object[0]);
                            }
                        }
                        zzjztVar = new zzjzt(clsZzd10);
                    } else {
                        zzjztVar = null;
                    }
                    zzjztVar = zzjzmVar;
                }
                if (zzjztVar != null) {
                    if (zzjzuVar != null) {
                        throw zzkam.zzc(this.zzb, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                    }
                    zzjzuVar = zzjztVar;
                }
                i3++;
                i2 = 0;
            }
        } else {
            zzjzuVar = null;
        }
        if (zzjzuVar != null) {
            return zzjzuVar;
        }
        if (z) {
            try {
                if (zzkam.zzd(type) == Continuation.class) {
                    this.zzw = true;
                    return null;
                }
            } catch (NoClassDefFoundError unused) {
            }
        }
        throw zzkam.zzc(this.zzb, i, "No Retrofit annotation found.", new Object[0]);
    }

    private final void zzd(int i, Type type) {
        if (zzkam.zzn(type)) {
            throw zzkam.zzc(this.zzb, i, "Parameter type must not include a type variable or wildcard: %s", type);
        }
    }

    private static Class zze(Class cls) {
        return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
    }

    private static /* synthetic */ String zzf(byte b, byte b2, String str, String str2, Class cls) {
        String simpleName = cls.getSimpleName();
        String simpleName2 = cls.getSimpleName();
        StringBuilder sb = new StringBuilder(simpleName.length() + b2 + simpleName2.length() + b);
        sb.append(simpleName);
        sb.append(str2);
        sb.append(simpleName2);
        sb.append(str);
        return sb.toString();
    }

    public final zzkab zza() {
        for (Annotation annotation : this.zzc) {
            if (annotation instanceof zzkau) {
                zzb("DELETE", ((zzkau) annotation).zza(), false);
            } else if (annotation instanceof zzkay) {
                zzb(ShareTarget.METHOD_GET, ((zzkay) annotation).zza(), false);
            } else if (annotation instanceof zzkaz) {
                zzb("HEAD", ((zzkaz) annotation).zza(), false);
            } else if (annotation instanceof zzkbg) {
                zzb("PATCH", ((zzkbg) annotation).zza(), true);
            } else if (annotation instanceof zzkbh) {
                zzb(ShareTarget.METHOD_POST, ((zzkbh) annotation).zza(), true);
            } else if (annotation instanceof zzkbi) {
                zzb("PUT", ((zzkbi) annotation).zza(), true);
            } else if (annotation instanceof zzkbf) {
                zzb("OPTIONS", ((zzkbf) annotation).zza(), false);
            } else if (annotation instanceof zzkba) {
                zzkba zzkbaVar = (zzkba) annotation;
                zzb(zzkbaVar.zza(), zzkbaVar.zzb(), zzkbaVar.zzc());
            } else if (annotation instanceof zzkbd) {
                String[] strArrZza = ((zzkbd) annotation).zza();
                if (strArrZza.length == 0) {
                    throw zzkam.zza(this.zzb, null, "@Headers annotation is empty.", new Object[0]);
                }
                Headers.Builder builder = new Headers.Builder();
                for (String str : strArrZza) {
                    int iIndexOf = str.indexOf(58);
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                        throw zzkam.zza(this.zzb, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                    }
                    String strSubstring = str.substring(0, iIndexOf);
                    String strTrim = str.substring(iIndexOf + 1).trim();
                    if (FileSyncModel.ContentTypeHeader.equalsIgnoreCase(strSubstring)) {
                        try {
                            this.zzt = MediaType.get(strTrim);
                        } catch (IllegalArgumentException e) {
                            throw zzkam.zza(this.zzb, e, "Malformed content type: %s", strTrim);
                        }
                    } else {
                        builder.add(strSubstring, strTrim);
                    }
                }
                this.zzs = builder.build();
            } else if (annotation instanceof zzkbe) {
                if (this.zzp) {
                    throw zzkam.zza(this.zzb, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.zzq = true;
            } else if (!(annotation instanceof zzkax)) {
                continue;
            } else {
                if (this.zzq) {
                    throw zzkam.zza(this.zzb, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.zzp = true;
            }
        }
        if (this.zzn == null) {
            throw zzkam.zza(this.zzb, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
        if (!this.zzo) {
            if (this.zzq) {
                throw zzkam.zza(this.zzb, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
            if (this.zzp) {
                throw zzkam.zza(this.zzb, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
        }
        Annotation[][] annotationArr = this.zzd;
        int length = annotationArr.length;
        this.zzv = new zzjzu[length];
        int i = length - 1;
        int i2 = 0;
        while (i2 < length) {
            this.zzv[i2] = zzc(i2, this.zze[i2], annotationArr[i2], i2 == i);
            i2++;
        }
        if (this.zzr == null && !this.zzm) {
            throw zzkam.zza(this.zzb, null, "Missing either @%s URL or @Url parameter.", this.zzn);
        }
        if (this.zzp) {
            if (!this.zzf) {
                throw zzkam.zza(this.zzb, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
        } else if (!this.zzq && !this.zzo && this.zzh) {
            throw zzkam.zza(this.zzb, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
        }
        if (!this.zzq || this.zzg) {
            return new zzkab(this);
        }
        throw zzkam.zza(this.zzb, null, "Multipart method must contain at least one @Part.", new Object[0]);
    }
}
