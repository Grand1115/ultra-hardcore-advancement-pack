function uhap:progress

execute if score @s uhap_path_chosen matches 0 run tellraw @s [{"text":"=== CHOOSE YOUR PATH ===\n\n","color":"gold","bold":true},{"text":"⚔ Warrior [SELECT]\n","color":"gold"},{"text":"⛏ Miner [SELECT]\n","color":"gray"},{"text":"🌾 Farmer [SELECT]\n","color":"green"},{"text":"🧭 Explorer [SELECT]\n","color":"aqua"},{"text":"🏘 Trader [SELECT]","color":"yellow"}]

execute if score @s uhap_path matches 1 run tellraw @s {"text":"=== CURRENT PATH: WARRIOR ===","color":"gold"}

execute if score @s uhap_path matches 1 if entity @s[advancements={uhap:monster_hunter=true}] run tellraw @s {"text":"✅ Monster Hunter","color":"green"}
execute if score @s uhap_path matches 1 unless entity @s[advancements={uhap:monster_hunter=true}] run tellraw @s {"text":"☐ Monster Hunter","color":"gray"}

execute if score @s uhap_path matches 2 run tellraw @s {"text":"=== CURRENT PATH: MINER ===","color":"gray"}
execute if score @s uhap_path matches 2 run tellraw @s {"text":"Stone Age -> Iron -> Diamond -> Ancient Prospector -> Master Miner","color":"yellow"}

execute if score @s uhap_path matches 3 run tellraw @s {"text":"=== CURRENT PATH: FARMER ===","color":"green"}
execute if score @s uhap_path matches 3 run tellraw @s {"text":"Food -> Farming -> Harvests -> Master Farmer","color":"yellow"}

execute if score @s uhap_path matches 4 run tellraw @s {"text":"=== CURRENT PATH: EXPLORER ===","color":"aqua"}

execute if score @s uhap_path matches 4 if entity @s[advancements={uhap:master_traveller=true}] run tellraw @s {"text":"✅ Master Traveller","color":"green"}
execute if score @s uhap_path matches 4 unless entity @s[advancements={uhap:master_traveller=true}] run tellraw @s {"text":"☐ Master Traveller","color":"gray"}

execute if score @s uhap_path matches 4 if entity @s[advancements={uhap:master_ocean_explorer=true}] run tellraw @s {"text":"✅ Master Ocean Explorer","color":"green"}
execute if score @s uhap_path matches 4 unless entity @s[advancements={uhap:master_ocean_explorer=true}] run tellraw @s {"text":"☐ Master Ocean Explorer","color":"gray"}

execute if score @s uhap_path matches 4 if entity @s[advancements={uhap:master_structure_explorer=true}] run tellraw @s {"text":"✅ Master Structure Explorer","color":"green"}
execute if score @s uhap_path matches 4 unless entity @s[advancements={uhap:master_structure_explorer=true}] run tellraw @s {"text":"☐ Master Structure Explorer","color":"gray"}

execute if score @s uhap_path matches 4 if entity @s[advancements={uhap:master_explorer=true}] run tellraw @s {"text":"✅ Master Explorer","color":"green"}
execute if score @s uhap_path matches 4 unless entity @s[advancements={uhap:master_explorer=true}] run tellraw @s {"text":"☐ Master Explorer","color":"gray"}

execute if score @s uhap_path matches 5 run tellraw @s {"text":"=== CURRENT PATH: TRADER ===","color":"yellow"}
execute if score @s uhap_path matches 5 run tellraw @s {"text":"Village Visitor -> Village Supplier -> Master Trader","color":"gold"}

function uhap:journal/path
function uhap:journal/masteries
function uhap:journal/rank
function uhap:journal/ultimate
function uhap:journal/objectives
function uhap:journal/mastery_count
function uhap:journal/completion

scoreboard players set @s uhap_completion 0