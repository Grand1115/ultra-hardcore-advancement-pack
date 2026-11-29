tellraw @s {"text":" "}
tellraw @s {"text":"=== NEXT OBJECTIVE ===","color":"gold","bold":true}

execute if score @s uhap_path matches 1 unless entity @s[advancements={uhap:master_warrior=true}] run tellraw @s {"text":"NEXT: Complete Master Warrior","color":"yellow"}
execute if score @s uhap_path matches 1 if entity @s[advancements={uhap:master_warrior=true}] run tellraw @s {"text":"PATH COMPLETE","color":"green"}

execute if score @s uhap_path matches 2 unless entity @s[advancements={uhap:master_miner=true}] run tellraw @s {"text":"NEXT: Complete Master Miner","color":"yellow"}
execute if score @s uhap_path matches 2 if entity @s[advancements={uhap:master_miner=true}] run tellraw @s {"text":"PATH COMPLETE","color":"green"}

execute if score @s uhap_path matches 3 unless entity @s[advancements={uhap:harvest_master=true}] run tellraw @s {"text":"NEXT: Complete Harvest Master","color":"yellow"}
execute if score @s uhap_path matches 3 if entity @s[advancements={uhap:harvest_master=true}] run tellraw @s {"text":"PATH COMPLETE","color":"green"}

execute if score @s uhap_path matches 4 unless entity @s[advancements={uhap:master_explorer=true}] run tellraw @s {"text":"NEXT: Complete Master Explorer","color":"yellow"}
execute if score @s uhap_path matches 4 if entity @s[advancements={uhap:master_explorer=true}] run tellraw @s {"text":"PATH COMPLETE","color":"green"}

execute if score @s uhap_path matches 5 unless entity @s[advancements={uhap:master_trader=true}] run tellraw @s {"text":"NEXT: Complete Master Trader","color":"yellow"}
execute if score @s uhap_path matches 5 if entity @s[advancements={uhap:master_trader=true}] run tellraw @s {"text":"PATH COMPLETE","color":"green"}