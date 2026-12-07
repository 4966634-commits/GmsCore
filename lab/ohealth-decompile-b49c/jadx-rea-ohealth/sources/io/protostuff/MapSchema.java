package io.protostuff;

import com.oplus.aiunit.vision.loe;
import com.oplus.aiunit.vision.rqh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes12.dex */
public abstract class MapSchema<K, V> implements rqh<Map<K, V>> {
    public static final Set<String> a;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Map' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class MessageFactories {
        private static final /* synthetic */ MessageFactories[] $VALUES;
        public static final MessageFactories ConcurrentHashMap;
        public static final MessageFactories ConcurrentMap;
        public static final MessageFactories ConcurrentNavigableMap;
        public static final MessageFactories ConcurrentSkipListMap;
        public static final MessageFactories HashMap;
        public static final MessageFactories Hashtable;
        public static final MessageFactories IdentityHashMap;
        public static final MessageFactories LinkedHashMap;
        public static final MessageFactories Map;
        public static final MessageFactories NavigableMap;
        public static final MessageFactories Properties;
        public static final MessageFactories SortedMap;
        public static final MessageFactories TreeMap;
        public static final MessageFactories WeakHashMap;
        public final Class<?> typeClass;

        static {
            Class<HashMap> cls = HashMap.class;
            MessageFactories messageFactories = new MessageFactories("Map", 0, cls) { // from class: io.protostuff.MapSchema.MessageFactories.1
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new HashMap();
                }
            };
            Map = messageFactories;
            Class<TreeMap> cls2 = TreeMap.class;
            MessageFactories messageFactories2 = new MessageFactories("SortedMap", 1, cls2) { // from class: io.protostuff.MapSchema.MessageFactories.2
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new TreeMap();
                }
            };
            SortedMap = messageFactories2;
            MessageFactories messageFactories3 = new MessageFactories("NavigableMap", 2, cls2) { // from class: io.protostuff.MapSchema.MessageFactories.3
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new TreeMap();
                }
            };
            NavigableMap = messageFactories3;
            MessageFactories messageFactories4 = new MessageFactories("HashMap", 3, cls) { // from class: io.protostuff.MapSchema.MessageFactories.4
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new HashMap();
                }
            };
            HashMap = messageFactories4;
            MessageFactories messageFactories5 = new MessageFactories("LinkedHashMap", 4, LinkedHashMap.class) { // from class: io.protostuff.MapSchema.MessageFactories.5
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new LinkedHashMap();
                }
            };
            LinkedHashMap = messageFactories5;
            MessageFactories messageFactories6 = new MessageFactories("TreeMap", 5, cls2) { // from class: io.protostuff.MapSchema.MessageFactories.6
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new TreeMap();
                }
            };
            TreeMap = messageFactories6;
            MessageFactories messageFactories7 = new MessageFactories("WeakHashMap", 6, WeakHashMap.class) { // from class: io.protostuff.MapSchema.MessageFactories.7
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new WeakHashMap();
                }
            };
            WeakHashMap = messageFactories7;
            MessageFactories messageFactories8 = new MessageFactories("IdentityHashMap", 7, IdentityHashMap.class) { // from class: io.protostuff.MapSchema.MessageFactories.8
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new IdentityHashMap();
                }
            };
            IdentityHashMap = messageFactories8;
            MessageFactories messageFactories9 = new MessageFactories("Hashtable", 8, Hashtable.class) { // from class: io.protostuff.MapSchema.MessageFactories.9
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new Hashtable();
                }
            };
            Hashtable = messageFactories9;
            Class<ConcurrentHashMap> cls3 = ConcurrentHashMap.class;
            MessageFactories messageFactories10 = new MessageFactories("ConcurrentMap", 9, cls3) { // from class: io.protostuff.MapSchema.MessageFactories.10
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new ConcurrentHashMap();
                }
            };
            ConcurrentMap = messageFactories10;
            MessageFactories messageFactories11 = new MessageFactories("ConcurrentHashMap", 10, cls3) { // from class: io.protostuff.MapSchema.MessageFactories.11
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new ConcurrentHashMap();
                }
            };
            ConcurrentHashMap = messageFactories11;
            Class<ConcurrentSkipListMap> cls4 = ConcurrentSkipListMap.class;
            MessageFactories messageFactories12 = new MessageFactories("ConcurrentNavigableMap", 11, cls4) { // from class: io.protostuff.MapSchema.MessageFactories.12
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new ConcurrentSkipListMap();
                }
            };
            ConcurrentNavigableMap = messageFactories12;
            MessageFactories messageFactories13 = new MessageFactories("ConcurrentSkipListMap", 12, cls4) { // from class: io.protostuff.MapSchema.MessageFactories.13
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new ConcurrentSkipListMap();
                }
            };
            ConcurrentSkipListMap = messageFactories13;
            MessageFactories messageFactories14 = new MessageFactories("Properties", 13, Properties.class) { // from class: io.protostuff.MapSchema.MessageFactories.14
                {
                    a aVar = null;
                }

                @Override // io.protostuff.MapSchema.MessageFactories
                public <K, V> Map<K, V> newMessage() {
                    return new Properties();
                }
            };
            Properties = messageFactories14;
            $VALUES = new MessageFactories[]{messageFactories, messageFactories2, messageFactories3, messageFactories4, messageFactories5, messageFactories6, messageFactories7, messageFactories8, messageFactories9, messageFactories10, messageFactories11, messageFactories12, messageFactories13, messageFactories14};
        }

        public /* synthetic */ MessageFactories(String str, int i, Class cls, a aVar) {
            this(str, i, cls);
        }

        public static boolean accept(String str) {
            return MapSchema.a.contains(str);
        }

        public static MessageFactories getFactory(Class<? extends Map<?, ?>> cls) {
            if (cls.getName().startsWith("java.util")) {
                return valueOf(cls.getSimpleName());
            }
            return null;
        }

        public static MessageFactories valueOf(String str) {
            return (MessageFactories) Enum.valueOf(MessageFactories.class, str);
        }

        public static MessageFactories[] values() {
            return (MessageFactories[]) $VALUES.clone();
        }

        public abstract /* synthetic */ Map newMessage();

        public Class<?> typeClass() {
            return this.typeClass;
        }

        private MessageFactories(String str, int i, Class cls) {
            this.typeClass = cls;
        }

        public static MessageFactories getFactory(String str) {
            return valueOf(str);
        }
    }

    public class a extends loe<Map<K, V>> {
    }

    static {
        MessageFactories[] messageFactoriesArrValues = MessageFactories.values();
        a = new HashSet(messageFactoriesArrValues.length);
        for (MessageFactories messageFactories : messageFactoriesArrValues) {
            a.add(messageFactories.name());
        }
    }
}
