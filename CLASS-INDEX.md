# Runtime class ↔ tree file index

A class seen at runtime and the file you can read usually share no name, because the jar was
renamed and re-obfuscated. This table is the pairing, with the evidence level for each row:

* **CONFIRMED** — two or more of the class's own runtime strings appear verbatim in that file,
  so the pairing is verified; the file's name is the real name.
* **PARTIAL** — one string matches.
* **UNCONFIRMED** — the pairing comes from structural evidence (shared method bodies, shared
  literals, or the rename table) and the class's strings appear in that file only as `<enc:…>`
  markers, so the source cannot corroborate it.

112 pairings: 67 confirmed, 33 partial, 12 unconfirmed.
The `via` column says which hop produced the pairing: `direct` (the tables name this class),
`via-dist` (shared bodies/literals with the renamed jar), `via-rename` (the rename table), or
`direct-literals` (the class's strings matched the file without any intermediate jar).

| tree file | runtime class | evidence | via |
|---|---|---|---|
| `org/rusherhack/client/RusherhackImpl49.java` | `org.rusherhack.client.џ` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/AirPlace.java` | `org.rusherhack.client.impl.Ɉ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Anchor.java` | `org.rusherhack.client.impl.Ќ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Announcer.java` | `org.rusherhack.client.impl.Ɲ` | PARTIAL | direct |
| `org/rusherhack/client/impl/AntiSpam.java` | `org.rusherhack.client.impl.ƶ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ArmorAlert.java` | `org.rusherhack.client.impl.Ϋ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Aura.java` | `org.rusherhack.client.impl.ǰ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoArmor.java` | `org.rusherhack.client.impl.ȟ` | PARTIAL | direct |
| `org/rusherhack/client/impl/AutoBreed.java` | `org.rusherhack.client.impl.Ş` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/AutoDisconnect.java` | `org.rusherhack.client.impl.ɹ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoEXP.java` | `org.rusherhack.client.impl.Ū` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoEat.java` | `org.rusherhack.client.impl.Ș` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoFish.java` | `org.rusherhack.client.impl.ɉ` | PARTIAL | direct |
| `org/rusherhack/client/impl/AutoMine.java` | `org.rusherhack.client.impl.ɶ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoMount.java` | `org.rusherhack.client.impl.Ӯ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoNametag.java` | `org.rusherhack.client.impl.đ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoReconnect.java` | `org.rusherhack.client.impl.ĵ` | PARTIAL | direct |
| `org/rusherhack/client/impl/AutoSorter.java` | `org.rusherhack.client.impl.Ѐ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoSurround.java` | `org.rusherhack.client.impl.Ȳ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoTool.java` | `org.rusherhack.client.impl.Ɯ` | PARTIAL | direct |
| `org/rusherhack/client/impl/AutoTotem.java` | `org.rusherhack.client.impl.ƭ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoTrader.java` | `org.rusherhack.client.impl.µ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoTrap.java` | `org.rusherhack.client.impl.ɯ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoTunnel.java` | `org.rusherhack.client.impl.ѭ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoWalk.java` | `org.rusherhack.client.impl.ʕ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoWeb.java` | `org.rusherhack.client.impl.Ҝ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/AutoWither.java` | `org.rusherhack.client.impl.Ъ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/BindManagerBaseImpl.java` | `org.rusherhack.client.impl.Ā` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/BlockOutline.java` | `org.rusherhack.client.impl.ù` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/BlockTweaks.java` | `org.rusherhack.client.impl.Ε` | PARTIAL | direct |
| `org/rusherhack/client/impl/BoatFly.java` | `org.rusherhack.client.impl.с` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Borders.java` | `org.rusherhack.client.impl.Ő` | CONFIRMED | direct |
| `org/rusherhack/client/impl/BossStack.java` | `org.rusherhack.client.impl.Ȋ` | PARTIAL | direct |
| `org/rusherhack/client/impl/BowSpam.java` | `org.rusherhack.client.impl.Ф` | CONFIRMED | direct |
| `org/rusherhack/client/impl/BreakESP.java` | `org.rusherhack.client.impl.Ħ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Chams.java` | `org.rusherhack.client.impl.Ý` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ChatAppend.java` | `org.rusherhack.client.impl.ş` | PARTIAL | direct |
| `org/rusherhack/client/impl/ChorusControl.java` | `org.rusherhack.client.impl.ȼ` | PARTIAL | direct |
| `org/rusherhack/client/impl/ClientSideTime.java` | `org.rusherhack.client.impl.ɾ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Colors.java` | `org.rusherhack.client.impl.Ŧ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Config.java` | `org.rusherhack.client.impl.ӡ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Crosshair.java` | `org.rusherhack.client.impl.պ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/CustomFont.java` | `org.rusherhack.client.impl.ú` | PARTIAL | direct |
| `org/rusherhack/client/impl/Debug.java` | `org.rusherhack.client.impl.Ƹ` | PARTIAL | direct |
| `org/rusherhack/client/impl/ESP.java` | `org.rusherhack.client.impl.Ǒ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ElytraFly.java` | `org.rusherhack.client.impl.Ű` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ElytraTweaks.java` | `org.rusherhack.client.impl.Й` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ExtraChat.java` | `org.rusherhack.client.impl.Ƥ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ExtraChest.java` | `org.rusherhack.client.impl.ҁ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ExtraCraft.java` | `org.rusherhack.client.impl.Ե` | PARTIAL | direct |
| `org/rusherhack/client/impl/ExtraSign.java` | `org.rusherhack.client.impl.ø` | PARTIAL | direct |
| `org/rusherhack/client/impl/ExtraTab.java` | `org.rusherhack.client.impl.ѱ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ExtraTooltips.java` | `org.rusherhack.client.impl.ӭ` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/FancyChat.java` | `org.rusherhack.client.impl.œ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/FastBreak.java` | `org.rusherhack.client.impl.Ɛ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Flight.java` | `org.rusherhack.client.impl.ɻ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Freecam.java` | `org.rusherhack.client.impl.ʜ` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/FullBright.java` | `org.rusherhack.client.impl.ĝ` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/HUD.java` | `org.rusherhack.client.impl.ӿ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Hitmarkers.java` | `org.rusherhack.client.impl.Ӂ` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/HoleFiller.java` | `org.rusherhack.client.impl.ɑ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/HotbarReplenish.java` | `org.rusherhack.client.impl.я` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Language.java` | `org.rusherhack.client.impl.μ` | PARTIAL | direct |
| `org/rusherhack/client/impl/ListHudElementImpl.java` | `org.rusherhack.client.impl.Ӟ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ListHudElementImpl4.java` | `org.rusherhack.client.impl.Ď` | CONFIRMED | direct |
| `org/rusherhack/client/impl/LogoutSpots.java` | `org.rusherhack.client.impl.Ҙ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Nametags.java` | `org.rusherhack.client.impl.Ԛ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/NewChunks.java` | `org.rusherhack.client.impl.ш` | CONFIRMED | direct |
| `org/rusherhack/client/impl/NoFall.java` | `org.rusherhack.client.impl.Ϯ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/NoRender.java` | `org.rusherhack.client.impl.Č` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/NotificationManagerImpl.java` | `org.rusherhack.client.impl.ʫ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Notifier.java` | `org.rusherhack.client.impl.Գ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Nuker.java` | `org.rusherhack.client.impl.ɂ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/PanelItemBaseImpl.java` | `org.rusherhack.client.impl.ŝ` | PARTIAL | direct |
| `org/rusherhack/client/impl/PingSpoof.java` | `org.rusherhack.client.impl.Ϩ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/PvpInfo.java` | `org.rusherhack.client.impl.Ջ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Quiver.java` | `org.rusherhack.client.impl.Ώ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Renderable2DImpl.java` | `org.rusherhack.client.impl.Н` | PARTIAL | direct |
| `org/rusherhack/client/impl/ResizeableHudElementImpl2.java` | `org.rusherhack.client.impl.ɣ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ResizeableHudElementImpl4.java` | `org.rusherhack.client.impl.ǵ` | PARTIAL | direct |
| `org/rusherhack/client/impl/ResizeableHudElementImpl5.java` | `org.rusherhack.client.impl.մ` | PARTIAL | direct |
| `org/rusherhack/client/impl/ResizeableWindowImpl.java` | `org.rusherhack.client.impl.Ś` | PARTIAL | direct |
| `org/rusherhack/client/impl/ResizeableWindowImpl2.java` | `org.rusherhack.client.impl.ԓ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ResizeableWindowImpl3.java` | `org.rusherhack.client.impl.ϓ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ResizeableWindowImpl6.java` | `org.rusherhack.client.impl.х` | PARTIAL | direct |
| `org/rusherhack/client/impl/RichPresence.java` | `org.rusherhack.client.impl.ͽ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/RotationLock.java` | `org.rusherhack.client.impl.І` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/RusherCrypt.java` | `org.rusherhack.client.impl.Թ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Rusherhack$239.java` | `org.rusherhack.client.impl.ǖ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Rusherhack$271.java` | `org.rusherhack.client.impl.ӌ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Rusherhack$32.java` | `org.rusherhack.client.impl.Ê` | CONFIRMED | direct |
| `org/rusherhack/client/impl/RusherhackImpl32.java` | `org.rusherhack.client.impl.Î` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Scaffold.java` | `org.rusherhack.client.impl.ӳ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Search.java` | `org.rusherhack.client.impl.Ͱ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/SelfBlock.java` | `org.rusherhack.client.impl.ŀ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ShortListHudElementImpl5.java` | `org.rusherhack.client.impl.ƍ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/SourceRemover.java` | `org.rusherhack.client.impl.ϡ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Speed.java` | `org.rusherhack.client.impl.ʟ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Step.java` | `org.rusherhack.client.impl.Ϗ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/ThemeBaseImpl.java` | `org.rusherhack.client.impl.Մ` | PARTIAL | direct |
| `org/rusherhack/client/impl/TickShift.java` | `org.rusherhack.client.impl.ҵ` | PARTIAL | direct |
| `org/rusherhack/client/impl/Timestamps.java` | `org.rusherhack.client.impl.ѓ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Tracers.java` | `org.rusherhack.client.impl.җ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Trajectories.java` | `org.rusherhack.client.impl.ă` | PARTIAL | direct |
| `org/rusherhack/client/impl/Translate.java` | `org.rusherhack.client.impl.Ԟ` | PARTIAL | direct |
| `org/rusherhack/client/impl/TridentTweaks.java` | `org.rusherhack.client.impl.ɲ` | PARTIAL | direct |
| `org/rusherhack/client/impl/ViewModel.java` | `org.rusherhack.client.impl.լ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/Waypoints.java` | `org.rusherhack.client.impl.φ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/WindowHandlerBaseImpl.java` | `org.rusherhack.client.impl.Ո` | PARTIAL | direct |
| `org/rusherhack/client/impl/events/game/render/Render$30.java` | `org.rusherhack.client.impl.events.game.render.Ճ` | CONFIRMED | direct |
| `org/rusherhack/client/impl/render/FontRendererImpl.java` | `org.rusherhack.client.impl.render.Ț` | UNCONFIRMED | direct |
| `org/rusherhack/client/impl/render/RenderImpl7.java` | `org.rusherhack.client.impl.render.ɭ` | UNCONFIRMED | direct |

## Classes without a pairing

246 obfuscated classes that carry runtime strings are not in this table: they have no
counterpart under any fingerprint, or their strings are too common to discriminate. They are
not guessed at here — an invented pairing is worse than a missing one.

Regenerate with `python tools/name_chain.py`, which reads `tmp/name-chain.tsv` back in.
