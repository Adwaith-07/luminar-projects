<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flower Mart | Flowers</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #fff8f5;
            color: #354b3c;
        }

        header {
            background: #355b45;
            color: white;
            padding: 22px 50px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        header h1 {
            font-size: 27px;
        }

        header span {
            color: #f6c8cf;
        }

        .container {
            padding: 45px 7%;
        }

        .heading {
            margin-bottom: 30px;
        }

        .heading h2 {
            font-size: 32px;
            margin-bottom: 10px;
        }

        .heading p {
            color: #829084;
        }

        .flower-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 25px;
        }

        .flower-card {
            background: white;
            padding: 28px;
            border-radius: 16px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.06);
            border: 1px solid #f3e5e1;
        }

        .flower-icon {
            font-size: 42px;
            margin-bottom: 18px;
        }

        .flower-card h3 {
            font-size: 21px;
            margin-bottom: 10px;
        }

        .flower-card p {
            color: #829084;
        }

        .empty {
            background: white;
            padding: 30px;
            border-radius: 12px;
            color: #829084;
        }

        footer {
            text-align: center;
            padding: 25px;
            color: #829084;
        }
        .add-flower {
    background: white;
    padding: 25px;
    border-radius: 16px;
    margin-bottom: 30px;
    border: 1px solid #f3e5e1;
}

.delete-btn {
    margin-top: 15px;
    padding: 10px 18px;
    background: #c65353;
    color: white;
    border: none;
    border-radius: 8px;
    cursor: pointer;
}

.add-flower h3 {
    margin-bottom: 18px;
}

.add-flower input {
    padding: 12px;
    width: 260px;
    border: 1px solid #ddd;
    border-radius: 8px;
    outline: none;
}

.add-flower button {
    padding: 12px 22px;
    background: #355b45;
    color: white;
    border: none;
    border-radius: 8px;
    cursor: pointer;
}

.add-flower button:hover {
    background: #294735;
}
.edit-btn {
    display: inline-block;
    margin-top: 15px;
    padding: 10px 18px;
    background: #d6a84b;
    color: white;
    text-decoration: none;
    border-radius: 8px;
}
    </style>
</head>

<body>

<header>
    <h1>🌸 Flower <span>Mart</span></h1>
    <p>Where every flower tells a story</p>
    <a href="/" style="color:white; text-decoration:none;">
    ← Dashboard
</a>
</header>

<div class="container">

    <div class="heading">
        <h2>Our Flowers 🌷</h2>
        <p>Explore our beautiful collection of flowers.</p>
    </div>
    <div class="add-flower">

    <h3>🌷 Add a New Flower</h3>

    <form action="/add-flower" method="post">

        <input type="text"
               name="flowerName"
               placeholder="Enter flower name"
               required>

        <button type="submit">Add Flower</button>

    </form>

</div>

    <div class="flower-grid">

        <c:forEach var="flower" items="${flowers}">

            <div class="flower-card">

                <div class="flower-icon">🌺</div>

                <h3>${flower.flowerName}</h3>

                <p>Flower ID: ${flower.flowerId}</p>
                <a href="/edit-flower/${flower.flowerId}" class="edit-btn">
    Edit
</a>
                <form action="/delete-flower/${flower.flowerId}" method="post"
      onsubmit="return confirm('Are you sure you want to delete this flower?');">

    <button type="submit" class="delete-btn">Delete</button>

</form>

            </div>

        </c:forEach>

    </div>

    <c:if test="${empty flowers}">
        <div class="empty">
            No flowers are currently available.
        </div>
    </c:if>

</div>

<footer>
    © 2026 Flower Mart | Made with 🌸
</footer>

</body>
</html>