import math

stopwords = {
    "a", "acá", "ahí", "al", "algo", "algunas", "algunos", "ante", "antes",
    "como", "con", "contra", "cual", "cuando", "de", "del", "desde",
    "donde", "durante", "e", "el", "ella", "ellas", "ellos", "en",
    "entre", "era", "erais", "eran", "eras", "eres", "es", "esa",
    "esas", "ese", "eso", "esos", "esta", "estaba", "estaban",
    "estado", "estais", "estamos", "estan", "estar", "estas",
    "este", "estos", "estoy", "fue", "fueron", "fui", "fuimos",
    "ha", "hace", "hacia", "han", "hasta", "hay", "la", "las",
    "le", "les", "lo", "los", "me", "mi", "mis", "mucho", "muy",
    "no", "nos", "nosotros", "o", "os", "otra", "otros", "para",
    "pero", "poco", "por", "porque", "que", "quien", "se", "ser",
    "si", "sin", "sobre", "su", "sus", "te", "tiene", "tu", "tus",
    "un", "una", "uno", "unos", "y", "ya"
}

def leer_documento(ruta):
    with open(ruta, "r", encoding="utf-8") as archivo:
        return archivo.read()

def vectorizar(palabras, vocabulario):
    vector = []
    for palabra in vocabulario:
        vector.append(palabras.count(palabra))
    return vector

def producto_punto(v1, v2):
    suma = 0
    for i in range(len(v1)):
        suma += v1[i] * v2[i]
    return suma

def norma(v):
    suma = 0
    for x in v:
        suma += x ** 2
    return math.sqrt(suma)

def similitud_coseno(v1, v2):
    d = norma(v1) * norma(v2)
    if d == 0:
        return 0
    return producto_punto(v1, v2) / d

texto1 = leer_documento("doc.txt")
texto2 = leer_documento("doc2.txt")

doc1 = [p for p in texto1.lower().split() if p not in stopwords]
doc2 = [p for p in texto2.lower().split() if p not in stopwords]

vocabulario = list(set(doc1 + doc2))

vector1 = vectorizar(doc1, vocabulario)
vector2 = vectorizar(doc2, vocabulario)

print("Documento 1:", doc1)
print("Documento 2:", doc2)
print("Vocabulario:", vocabulario)
print("Vector 1:", vector1)
print("Vector 2:", vector2)
print("Similitud del coseno:", similitud_coseno(vector1, vector2))