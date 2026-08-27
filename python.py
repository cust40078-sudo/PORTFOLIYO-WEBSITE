import pandas as pd
from sklearn.model_selection import train_test_split
from sklearn.linear_model import LinearRegression
from sklearn.metrics import mean_absolute_error

# Sample house dataset
data = {
    "area": [1000, 1200, 1500, 1800, 2000, 2200, 2500, 3000, 3500, 4000],
    "bedrooms": [2, 2, 3, 3, 3, 4, 4, 4, 5, 5],
    "bathrooms": [1, 2, 2, 2, 3, 3, 3, 4, 4, 5],
    "age": [10, 8, 5, 7, 4, 3, 6, 2, 1, 2],
    "price": [
        5000000,
        6000000,
        7500000,
        8500000,
        10000000,
        12000000,
        13500000,
        16000000,
        19000000,
        22000000
    ]
}

# Create DataFrame
df = pd.DataFrame(data)

# Features
X = df[["area", "bedrooms", "bathrooms", "age"]]

# Target
y = df["price"]

# Split data
X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42
)

# Create model
model = LinearRegression()

# Train model
model.fit(X_train, y_train)

# Test model
predictions = model.predict(X_test)

# Calculate error
error = mean_absolute_error(y_test, predictions)

print("House Price Prediction Model")
print("--------------------------------")

print("Mean Absolute Error:", round(error))

# Take user input
area = float(input("Enter house area (sq ft): "))
bedrooms = int(input("Enter number of bedrooms: "))
bathrooms = int(input("Enter number of bathrooms: "))
age = int(input("Enter house age: "))

# Prediction
new_house = [[area, bedrooms, bathrooms, age]]

predicted_price = model.predict(new_house)[0]

print("\nEstimated House Price:")
print("Rs.", round(predicted_price))