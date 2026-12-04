package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyIntMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public final class ㅤࣶࣾ࣫ {
    public static ArrayList<AEKey> ㅤࣦࣵࣥ(ㅤࣩࣻࣤ var0) throws InterruptedException {
        AEKeyIntMap var1;
        Queue var2 = ㅤࣦࣵࣥ(var1 = ㅤࣺ࣬ࣾ(var0));
        ArrayList var3 = new ArrayList();
        int var4 = 0;

        while (!var2.isEmpty()) {
            if (++var4 % 10 == 0) {
                ㅤࣦࣵࣥ();
            }

            AEKey var5 = (AEKey)var2.poll();
            var3.add(var5);
            ㅤࣦࣵࣥ(var5, var0, var1, var2);
        }

        return var3.size() == var0.ㅤࣦࣵࣥ() ? var3 : null;
    }

    private static AEKeyIntMap<AEKey> ㅤࣺ࣬ࣾ(ㅤࣩࣻࣤ var0) {
        AEKeyIntMap var1 = new AEKeyIntMap();
        Iterator var4 = var0.iterator();

        while (var4.hasNext()) {
            Entry var2;
            ㅤࣣࣵࣼ var3 = (ㅤࣣࣵࣼ)(var2 = (Entry)var4.next()).getValue();
            var1.addTo((AEKey)var2.getKey(), var3 == null ? 0 : var3.ㅤࣦࣵࣥ().size());
        }

        return var1;
    }

    private static Queue<AEKey> ㅤࣦࣵࣥ(AEKeyIntMap<AEKey> var0) {
        LinkedList var1 = new LinkedList();
        ObjectIterator var3 = var0.reference2IntEntrySet().fastIterator();

        while (var3.hasNext()) {
            it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry var2;
            if ((var2 = (it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry)var3.next()).getIntValue() == 0) {
                var1.offer((AEKey)var2.getKey());
            }
        }

        return var1;
    }

    private static void ㅤࣦࣵࣥ(AEKey var0, ㅤࣩࣻࣤ var1, AEKeyIntMap<AEKey> var2, Queue<AEKey> var3) {
        Iterator var6 = var1.iterator();

        while (var6.hasNext()) {
            Entry var4;
            ㅤࣣࣵࣼ var5;
            if ((var5 = (ㅤࣣࣵࣼ)(var4 = (Entry)var6.next()).getValue()) != null && var5.ㅤࣦࣵࣥ().containsKey(var0)) {
                AEKey var7 = (AEKey)var4.getKey();
                if (var2.addTo(var7, -1) == 1) {
                    var3.offer(var7);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
    }
}
