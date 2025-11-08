<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${pageTitle!"Animal Emporium"}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="/animals">Animal Emporium</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav"
                aria-controls="mainNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="mainNav">
            <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link active" aria-current="page" href="/animals">Animals</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/animals/new">Create Animal</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<main class="container py-4">
    <div class="d-flex flex-column flex-md-row gap-3 justify-content-between align-items-start align-items-md-center mb-4">
        <div>
            <h1 class="h3 mb-1">${pageTitle!"All Animals"}</h1>
            <p class="text-muted mb-0">
                <#if searchTerm??>
                    Showing results for "<strong>${searchTerm}</strong>"
                <#elseif selectedType??>
                    Showing animals of type "<strong>${selectedType}</strong>"
                <#else>
                    Browse animals currently in the emporium.
                </#if>
            </p>
        </div>
        <a class="btn btn-success" href="/animals/new">Add New Animal</a>
    </div>

    <form class="row g-2 align-items-center mb-4" action="/animals/search" method="get">
        <div class="col-sm-8 col-md-9 col-lg-10">
            <input type="text" class="form-control" name="name" placeholder="Search by name" value="${searchTerm!""}">
        </div>
        <div class="col-sm-4 col-md-3 col-lg-2 d-grid">
            <button type="submit" class="btn btn-outline-primary">Search</button>
        </div>
    </form>

    <#if animalList?? && (animalList?size > 0)>
        <div class="row g-4">
            <#list animalList as animal>
                <div class="col-12 col-md-6 col-xl-4">
                    <div class="card h-100 shadow-sm">
                        <#assign cardImage = animal.imageUrl?has_content?then(animal.imageUrl, "https://placehold.co/600x400?text=Animal")>
                        <img src="${cardImage}" class="card-img-top" alt="${animal.name} photo">
                        <div class="card-body">
                            <h5 class="card-title mb-1">${animal.name}</h5>
                            <h6 class="card-subtitle text-muted">${animal.type!"Unknown Type"}</h6>
                            <p class="card-text mt-3">${animal.description}</p>
                            <ul class="list-unstyled small text-muted mb-0">
                                <li><strong>Age:</strong> ${animal.age}</li>
                                <#if animal.addedDate??>
                                    <li><strong>Added:</strong> ${animal.addedDate?string["MMMM d, yyyy"]}</li>
                                </#if>
                            </ul>
                        </div>
                        <div class="card-footer bg-white d-flex flex-wrap gap-2">
                            <a class="btn btn-primary btn-sm" href="/animals/${animal.animalId}">Details</a>
                            <a class="btn btn-outline-secondary btn-sm" href="/animals/update/${animal.animalId}">Edit</a>
                            <a class="btn btn-outline-danger btn-sm" href="/animals/delete/${animal.animalId}"
                               onclick="return confirm('Delete ${animal.name}?');">Delete</a>
                        </div>
                    </div>
                </div>
            </#list>
        </div>
    <#else>
        <div class="alert alert-info" role="alert">
            No animals to display yet. Add a new animal to get started.
        </div>
    </#if>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
