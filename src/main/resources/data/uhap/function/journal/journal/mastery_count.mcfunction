scoreboard players set @s uhap_mastery_count 0

execute if entity @s[advancements={uhap:master_warrior=true}] run scoreboard players add @s uhap_mastery_count 1
execute if entity @s[advancements={uhap:master_miner=true}] run scoreboard players add @s uhap_mastery_count 1
execute if entity @s[advancements={uhap:master_farmer=true}] run scoreboard players add @s uhap_mastery_count 1
execute if entity @s[advancements={uhap:master_explorer=true}] run scoreboard players add @s uhap_mastery_count 1
execute if entity @s[advancements={uhap:master_trader=true}] run scoreboard players add @s uhap_mastery_count 1

tellraw @s {"text":" "}
tellraw @s {"text":"=== MASTERY COUNT ===","color":"gold","bold":true}
tellraw @s [{"text":"Completed: ","color":"yellow"},{"score":{"name":"@s","objective":"uhap_mastery_count"}},{"text":"/5","color":"green"}]