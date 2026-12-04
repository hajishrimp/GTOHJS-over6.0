package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeySet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class ㅤ࣯ࣴࣼ {
    public static List<List<AEKey>> ㅤࣦࣵࣥ(ㅤࣩࣻࣤ var0) throws InterruptedException {
        AEKeySet var1 = new AEKeySet();
        AEKeySet var2 = new AEKeySet();
        ArrayList var3 = new ArrayList();
        Iterator var4 = var0.iterator();

        while (var4.hasNext()) {
            Entry var5;
            AEKey var6 = (AEKey)(var5 = (Entry)var4.next()).getKey();
            if (!var1.contains(var6)) {
                ArrayList var7 = new ArrayList();
                ㅤࣦࣵࣥ(var6, (ㅤࣣࣵࣼ)var5.getValue(), var0, var1, var2, var7, var3, 0);
                if (var3.size() >= 10) {
                    break;
                }
            }

            if (var3.size() % 5 == 0) {
                ㅤࣦࣵࣥ();
            }
        }

        return var3;
    }

    private static boolean ㅤࣦࣵࣥ(
        AEKey var0, ㅤࣣࣵࣼ var1, ㅤࣩࣻࣤ var2, AEKeySet<AEKey> var3, AEKeySet<AEKey> var4, List<AEKey> var5, List<List<AEKey>> var6, int var7
    ) {
        if (var7 > 50) {
            return false;
        }

        var3.add(var0);
        var4.add(var0);
        var5.add(var0);
        if (var1 != null) {
            ObjectIterator var9 = var1.ㅤࣦࣵࣥ().keySet().iterator();

            while (var9.hasNext()) {
                AEKey var8 = (AEKey)var9.next();
                if (!var3.contains(var8)) {
                    if (ㅤࣦࣵࣥ(var8, var2.ㅤࣺ࣬ࣾ(var8), var2, var3, var4, var5, var6, var7 + 1) && var6.size() >= 10) {
                        return true;
                    }
                } else if (var4.contains(var8)) {
                    ㅤࣦࣵࣥ(var8, var5, var6);
                }
            }
        }

        var4.remove(var0);
        var5.remove(var5.size() - 1);
        return false;
    }

    private static void ㅤࣦࣵࣥ(AEKey var0, List<AEKey> var1, List<List<AEKey>> var2) {
        List var3;
        if ((var3 = ㅤࣦࣵࣥ(var0, var1)).size() > 1 && !ㅤࣦࣵࣥ(var3, var2)) {
            var2.add(var3);
        }
    }

    private static List<AEKey> ㅤࣦࣵࣥ(AEKey var0, List<AEKey> var1) {
        ArrayList var2 = new ArrayList();
        int var4;
        if ((var4 = ㅤࣺ࣬ࣾ(var0, var1)) >= 0) {
            for (int var3 = var1.size(); var4 < var3; var4++) {
                var2.add((AEKey)var1.get(var4));
            }
        }

        return var2;
    }

    private static int ㅤࣺ࣬ࣾ(AEKey var0, List<AEKey> var1) {
        for (int var2 = var1.size() - 1; var2 >= 0; var2--) {
            if (((AEKey)var1.get(var2)).equals(var0)) {
                return var2;
            }
        }

        return -1;
    }

    private static boolean ㅤࣦࣵࣥ(List<AEKey> var0, List<List<AEKey>> var1) {
        int var2 = var0.size();
        AEKeySet var3;
        (var3 = new AEKeySet(var2)).addAll(var0);
        Iterator var5 = var1.iterator();

        while (var5.hasNext()) {
            if ((var1 = (List)var5.next()).size() == var2) {
                AEKeySet var4;
                (var4 = new AEKeySet(var2)).addAll(var1);
                if (var4.equals(var3)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static void ㅤࣦࣵࣥ() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
    }
}
