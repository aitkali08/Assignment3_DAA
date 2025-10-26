import json
import networkx as nx
import matplotlib.pyplot as plt
import pandas as pd

with open('output.json', 'r') as file:
    data = json.load(file)

edges = data['edges']
G = nx.Graph()
for edge in edges:
    G.add_edge(edge['from'], edge['to'], weight=edge['weight'])

pos = nx.spring_layout(G)
weights = nx.get_edge_attributes(G, 'weight')

plt.figure(figsize=(6, 4))
nx.draw(G, pos, with_labels=True, node_color='skyblue', node_size=2000, font_size=14, font_weight='bold', edge_color='gray')
nx.draw_networkx_edge_labels(G, pos, edge_labels=weights, font_color='red')
plt.title(f"MST Graph (Total weight = {data['totalWeight']})")
plt.show()

df = pd.DataFrame(edges)
print("\nMST Edges Table:")
print(df)
print("\nTotal MST Weight:", data['totalWeight'])
