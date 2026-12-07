package com.alibaba.android.arouter.core;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/arouter/service/autowired")
/* loaded from: classes9.dex */
public class AutowiredServiceImpl implements AutowiredService {
    public LruCache<String, ISyringe> i;
    public List<String> j;

    public final ISyringe J2(Class<?> cls) {
        String name = cls.getName();
        try {
            if (!this.j.contains(name)) {
                ISyringe iSyringe = this.i.get(name);
                if (iSyringe == null) {
                    iSyringe = (ISyringe) Class.forName(cls.getName() + "$$ARouter$$Autowired").getConstructor(null).newInstance(null);
                }
                this.i.put(name, iSyringe);
                return iSyringe;
            }
        } catch (Exception unused) {
            this.j.add(name);
        }
        return null;
    }

    public final void R(Object obj, Class<?> cls) {
        if (cls == null) {
            cls = obj.getClass();
        }
        ISyringe iSyringeJ2 = J2(cls);
        if (iSyringeJ2 != null) {
            iSyringeJ2.inject(obj);
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass.getName().startsWith("android")) {
            return;
        }
        R(obj, superclass);
    }

    @Override // com.alibaba.android.arouter.facade.service.AutowiredService
    public void autowire(Object obj) {
        R(obj, null);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.i = new LruCache<>(50);
        this.j = new ArrayList();
    }
}
