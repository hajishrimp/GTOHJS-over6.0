# Spe4 versus spe2

Base release version: `5.7-spe4-for-gtocore-0.5.6-beta`.
The current `5.7-spe4_fix1-for-gtocore-0.5.6-beta` additionally repairs server-side
flash equipment rejection; see document 68 and the latest changelog section.
User-selected comparison baseline: `5.7-spe2-for-gtocore-0.5.6-beta`.
Spe3's Mod fixes are included in this spe2-to-spe4 comparison.

| Area | Spe2 | Spe4 |
| --- | --- | --- |
| Equipped Network Configuration Flash | No equipment-based placement binding | Any functional Curios slot can supply the stored frequency when an adaptive hatch is placed. |
| Hatch permission rejection | Manual frequency writes were team-restricted | Unauthorized auto-binding leaves the placed hatch at frequency 0 and shows the requested red message. |
| Manual flash interaction | Applying an empty flash could clear a hatch's frequency | Both right-click variants apply a valid saved frequency; empty or unauthorized writes preserve the hatch. Shift-right-click air clears only the flash. |
| Neutron Control Factory | Fixed 2048-batch contents also multiplied converted EU/t by 2048 | Fixed 2048-batch contents consume one recipe's converted EU/t; full material/output requirements remain. |
| ME Super Pattern Buffer Proxy | Could fail to share the main buffer's output and report blocked output | Shares the main buffer's item/fluid output correctly. |

"Equipped" means Curios accessory slots. Ordinary player inventory and cosmetic
slots do not supply the binding frequency. The short Chinese feature text uses
"饰品栏" to describe the implemented behavior accurately.

Implementation and verification records:
[flash behavior](68_network_flash_interactions_and_equipped_binding.md),
[neutron power](67_neutron_factory_single_recipe_power.md), and
[proxy output](43_super_pattern_proxy_output_and_universal_steam_buses.md).
Machines and recipes already present in spe2 are not repeated as new spe4 work.

## feat

- Equip the Network Configuration Flash to automatically bind newly placed
  adaptive energy hatches to its saved frequency.

## fix

- Correct excessive Neutron Control Factory power consumption.
- Restore ME Super Pattern Buffer Proxy item/fluid output.
- Prevent accidental hatch-frequency clearing and reject unauthorized binding.

## delate

None.

## Short commit summary

```text
feat:网络配置闪存放入饰品栏后自动绑定频率；fix:中子控制工厂耗能不合理、ME超级样板总成镜像无法输出
```

Native accessory use, placement and production remain subject to the gameplay
acceptance boundaries recorded in the linked feature documents.
