tellraw @s {"text":" "}
tellraw @s {"text":"=== OVERALL PROGRESS ===","color":"gold","bold":true}

execute if entity @s[advancements={uhap:master_warrior=true}] run scoreboard players add @s uhap_completion 1
execute if entity @s[advancements={uhap:master_miner=true}] run scoreboard players add @s uhap_completion 1
execute if entity @s[advancements={uhap:harvest_master=true}] run scoreboard players add @s uhap_completion 1
execute if entity @s[advancements={uhap:master_explorer=true}] run scoreboard players add @s uhap_completion 1
execute if entity @s[advancements={uhap:master_trader=true}] run scoreboard players add @s uhap_completion 1

tellraw @s {"text":"Masteries Completed:","color":"yellow"}
tellraw @s [{"score":{"name":"@s","objective":"uhap_completion"}},{"text":"/5","color":"green"}]