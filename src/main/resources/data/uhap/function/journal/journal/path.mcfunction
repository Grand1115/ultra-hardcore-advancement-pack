tellraw @s {"text":" "}
tellraw @s {"text":"=== CURRENT PATH ===","color":"gold","bold":true}

execute if score @s uhap_path matches 1 run tellraw @s {"text":"⚔ Warrior","color":"gold"}

execute if score @s uhap_path matches 1 if entity @s[advancements={uhap:master_warrior=true}] run tellraw @s {"text":"✅ Master Warrior","color":"green"}
execute if score @s uhap_path matches 1 unless entity @s[advancements={uhap:master_warrior=true}] run tellraw @s {"text":"☐ Master Warrior","color":"gray"}

execute if score @s uhap_path matches 2 run tellraw @s {"text":"⛏ Miner","color":"gray"}

execute if score @s uhap_path matches 3 run tellraw @s {"text":"🌾 Farmer","color":"green"}

execute if score @s uhap_path matches 4 run tellraw @s {"text":"🧭 Explorer","color":"aqua"}

execute if score @s uhap_path matches 5 run tellraw @s {"text":"🏘 Trader","color":"yellow"}