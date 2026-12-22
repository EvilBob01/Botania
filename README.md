![](web/assets/img/logo.png)  
# Botania: High Yield

> ⚠️ **This is an unofficial community fork of [Botania](https://github.com/VazkiiMods/Botania)** by [EvilBob01](https://github.com/EvilBob01), tracking the upstream NeoForge 1.21.1 porting branch. The `neoforge-1.21.1` branch here mirrors upstream's port with any additional fixes on top. Alpha quality — use at your own risk.

## Why this fork exists

Official Botania is being ported to NeoForge 1.21.1 by the upstream team on the
[`1.21.1-porting`](https://github.com/VazkiiMods/Botania/tree/1.21.1-porting) branch, but that port is
still in progress and doesn't build/run standalone yet. This fork tracks that branch closely
(merging upstream commits in regularly) so it stays buildable on NeoForge 1.21.1, and layers a
small set of early-game gameplay tweaks on top — see below.

Those tweaks are a deliberate philosophy shift, not just a bugfix branch. In My opinion Vanilla Botania leans on
inherent complexity for its mana economy — Dandelifeon, for example, expects players to
understand Conway's Game of Life to get good output. This fork instead favors economies of scale:
Enchanted Soil removes the decay penalty on Hydroangeas, Daybloom, and Nightshade, so an alternate path to
more mana is building bigger — jumbo Hydroangea towers, entire fields of Daybloom and Nightshade —
rather than mastering a puzzle mechanic. It's mabye an easier, more approachable take on the game.
But I like to think it shifts the challenge from puzzles to effiecent design. 

## Custom Changes (EvilBob01 fork)

The following features are **not** present in upstream Botania and have been added on top of the
NeoForge 1.21.1 port:

| Change | Type | Summary |
|---|---|---|
| [Enchanted Soil](#enchanted-soil) | New block | Grass-like block that stops early-game flowers from decaying |
| [Overgrowth Seed](#overgrowth-seed) | New item | Crafted from 9 wheat seeds; converts grass into Enchanted Soil |
| [Daybloom](#daybloom-re-added) | Re-added flower | Removed upstream in an earlier version; restored with decay logic |
| [Nightshade](#nightshade-re-added) | Re-added flower | Removed upstream in an earlier version; restored with decay logic |
| [Hydroangeas](#hydroangeas-modified) | Modified flower | Now also skips decay when planted on Enchanted Soil |

### Enchanted Soil
A special grass-like block, craftable via the Overgrowth Seed. Any of the three low-tier
mana-generating flowers (Daybloom, Nightshade, Hydroangeas) placed on top will **never decay** —
their passive decay timer is reset every tick while the flower sits on Enchanted Soil. It behaves
like normal grass otherwise (tillable, can be walked on, supports flowers/crops).

### Overgrowth Seed
A new craftable item, since there's no other in-world way to obtain Enchanted Soil.
- **Recipe:** fill a 3×3 crafting grid with wheat seeds (9 total).
- **Use:** right-click any grass block to convert it into Enchanted Soil. The seed is consumed on use.

### Daybloom (re-added)
Present in older versions of Botania but removed upstream; restored here as a low-tier generating
flower that produces mana **only during daylight hours**.
- **Recipe (Petal Apothecary):** 2 yellow, 1 orange and 1 light blue petal — the original 1.7.10 recipe.
- Generates 1 mana every 20 ticks while the sun is up.
- Maximum mana pool: 300.
- Decays after ~1 hour (72 000 ticks) unless planted on Enchanted Soil, same as Hydroangeas and
  Nightshade — so the three early flowers are consistent with each other.

### Nightshade (re-added)
The nocturnal counterpart to Daybloom, restored the same way: a low-tier generating flower that
produces mana **only at night**.
- **Recipe (Petal Apothecary):** 2 black, 1 purple and 1 gray petal — the original 1.7.10 recipe.
- Generates 1 mana every 20 ticks while it is night.
- Maximum mana pool: 300.
- Decays after ~1 hour (72 000 ticks) unless planted on Enchanted Soil, same as Daybloom and
  Hydroangeas.

Upstream uses those same petals for the decorative Daybloom and Nightshade Motifs. Here, motifs are made
by infusing the real flower in a mana pool with an Alchemy Catalyst (2,500 mana), like the Hydroangeas Motif.

### Hydroangeas (modified)
Hydroangeas already existed upstream with its own ~1 hour decay timer. We added the same Enchanted
Soil check used by Daybloom and Nightshade, so planting it on Enchanted Soil now suppresses that
decay timer too — no other behavior was changed.

> Daybloom, Nightshade, and Hydroangeas are intentionally the lowest-output generating flowers in
> the mod, which is what makes Enchanted Soil a meaningful early-game crafting goal rather than
> something that trivializes progression.

---

Botania is a [Minecraft](https://minecraft.net/) tech mod themed around natural magic. It's inspired by other magic mods, such as [Thaumcraft](https://www.curseforge.com/minecraft/mc-mods/thaumcraft) or [Blood Magic](https://www.curseforge.com/minecraft/mc-mods/blood-magic).  

Botania is licensed under the [Botania License](http://botaniamod.net/license.php)

For information on contributing, please read `CONTRIBUTING.md`.

