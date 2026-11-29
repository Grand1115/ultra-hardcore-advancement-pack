scoreboard players set @s uhap_mastery_count 0
scoreboard players set @s uhap_ultimate_progress 0

execute if score @s warrior_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s miner_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s farmer_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s explorer_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s trader_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1

execute if entity @s[advancements={uhap:the_survivor_awakens=true}] run scoreboard players add @s uhap_ultimate_progress 1
execute if entity @s[advancements={uhap:living_legend=true}] run scoreboard players add @s uhap_ultimate_progress 1
execute if entity @s[advancements={uhap:survivors_legacy=true}] run scoreboard players add @s uhap_ultimate_progress 1
execute if entity @s[advancements={uhap:one_with_the_world=true}] run scoreboard players add @s uhap_ultimate_progress 1
execute if entity @s[advancements={uhap:ultimate_survivor=true}] run scoreboard players add @s uhap_ultimate_progress 1

execute if score @s uhap_path matches 1 run data modify storage uhap:temp page1 set value "UHAP SURVIVOR JOURNAL\n\nCurrent Path:\nWarrior"
execute if score @s uhap_path matches 2 run data modify storage uhap:temp page1 set value "UHAP SURVIVOR JOURNAL\n\nCurrent Path:\nMiner"
execute if score @s uhap_path matches 3 run data modify storage uhap:temp page1 set value "UHAP SURVIVOR JOURNAL\n\nCurrent Path:\nFarmer"
execute if score @s uhap_path matches 4 run data modify storage uhap:temp page1 set value "UHAP SURVIVOR JOURNAL\n\nCurrent Path:\nExplorer"
execute if score @s uhap_path matches 5 run data modify storage uhap:temp page1 set value "UHAP SURVIVOR JOURNAL\n\nCurrent Path:\nTrader"

execute if score @s uhap_mastery_count matches 0 run data modify storage uhap:temp page1 append value "\n\nMasteries: 0/5"
execute if score @s uhap_mastery_count matches 1 run data modify storage uhap:temp page1 append value "\n\nMasteries: 1/5"
execute if score @s uhap_mastery_count matches 2 run data modify storage uhap:temp page1 append value "\n\nMasteries: 2/5"
execute if score @s uhap_mastery_count matches 3 run data modify storage uhap:temp page1 append value "\n\nMasteries: 3/5"
execute if score @s uhap_mastery_count matches 4 run data modify storage uhap:temp page1 append value "\n\nMasteries: 4/5"
execute if score @s uhap_mastery_count matches 5 run data modify storage uhap:temp page1 append value "\n\nMasteries: 5/5"

data modify storage uhap:temp page2 set value "ULTIMATE SURVIVOR"

execute if entity @s[advancements={uhap:the_survivor_awakens=true}] run data modify storage uhap:temp page2 append value "\n\n✅ Awakens"
execute unless entity @s[advancements={uhap:the_survivor_awakens=true}] run data modify storage uhap:temp page2 append value "\n\n☐ Awakens"

execute if entity @s[advancements={uhap:living_legend=true}] run data modify storage uhap:temp page2 append value "\n✅ Living Legend"
execute unless entity @s[advancements={uhap:living_legend=true}] run data modify storage uhap:temp page2 append value "\n☐ Living Legend"

execute if entity @s[advancements={uhap:survivors_legacy=true}] run data modify storage uhap:temp page2 append value "\n✅ Survivor's Legacy"
execute unless entity @s[advancements={uhap:survivors_legacy=true}] run data modify storage uhap:temp page2 append value "\n☐ Survivor's Legacy"

execute if entity @s[advancements={uhap:one_with_the_world=true}] run data modify storage uhap:temp page2 append value "\n✅ One With The World"
execute unless entity @s[advancements={uhap:one_with_the_world=true}] run data modify storage uhap:temp page2 append value "\n☐ One With The World"

execute if entity @s[advancements={uhap:ultimate_survivor=true}] run data modify storage uhap:temp page2 append value "\n✅ Ultimate Survivor"
execute unless entity @s[advancements={uhap:ultimate_survivor=true}] run data modify storage uhap:temp page2 append value "\n☐ Ultimate Survivor"

execute unless entity @s[advancements={uhap:one_with_the_world=true}] run data modify storage uhap:temp page3 set value "NEXT OBJECTIVE\n\nOne With The World"

execute if entity @s[advancements={uhap:one_with_the_world=true}] unless entity @s[advancements={uhap:ultimate_survivor=true}] run data modify storage uhap:temp page3 set value "NEXT OBJECTIVE\n\nUltimate Survivor"

execute if entity @s[advancements={uhap:ultimate_survivor=true}] run data modify storage uhap:temp page3 set value "NEXT OBJECTIVE\n\nCompleted"
