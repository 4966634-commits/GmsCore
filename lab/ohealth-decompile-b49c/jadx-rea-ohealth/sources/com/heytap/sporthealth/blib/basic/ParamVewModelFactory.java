package com.heytap.sporthealth.blib.basic;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.xt7;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public class ParamVewModelFactory extends ViewModelProvider.NewInstanceFactory {
    public Object a;

    public ParamVewModelFactory(Object obj) {
        this.a = obj;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public <T extends ViewModel> T create(@NonNull Class<T> cls) {
        if (!AndroidViewModel.class.isAssignableFrom(cls)) {
            try {
                return cls.getConstructor(Application.class, Object.class).newInstance(xt7.i(), this.a);
            } catch (Exception e) {
                iha.a(" ********** create ViewModel must achieve constructor(Application.class, Object.class) ************ ");
                iha.i(e);
                return (T) super.create(cls);
            }
        }
        try {
            return cls.getConstructor(Application.class).newInstance(xt7.i());
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        }
    }
}
